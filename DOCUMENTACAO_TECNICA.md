# 📚 Documentação Técnica - ORYN

## 🏗️ Arquitetura MVVM Detalhada

### Camada de Dados (Data Layer)

#### 1. **Model (TransactionEntity.kt)**
```kotlin
@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val title: String,
    val amount: Double,
    val type: TransactionType,
    val category: String,
    val date: Long
)
```

**Responsabilidade:** Representa a estrutura de dados que será armazenada no banco.

#### 2. **DAO (TransactionDao.kt)**
Interface que define todas as operações SQL possíveis:
- `getAllTransactions()`: Retorna Flow<List> de todas as transações
- `getRecentTransactions()`: Retorna as 5 últimas transações
- `getTotalByType()`: Calcula soma por tipo (INCOME/EXPENSE)
- `getExpensesByCategory()`: Agrupa despesas por categoria para o gráfico
- `insertTransaction()`: Insere nova transação
- `deleteTransaction()`: Remove transação

**Por que Flow?** Permite observar mudanças no banco em tempo real. Quando você adiciona uma transação, a UI atualiza automaticamente.

#### 3. **Database (OrynDatabase.kt)**
```kotlin
@Database(entities = [TransactionEntity::class], version = 1)
@TypeConverters(Converters::class)
abstract class OrynDatabase : RoomDatabase()
```

**Singleton:** Uma única instância do banco para todo o app.

#### 4. **Repository (TransactionRepository.kt)**
Camada intermediária entre ViewModel e Banco. Encapsula a lógica de acesso aos dados.

**Vantagens:**
- Se no futuro quiser adicionar API remota, só muda o repository
- ViewModel não sabe se os dados vêm do banco local ou da nuvem
- Facilita testes unitários (mock do repository)

### Camada de Apresentação (Presentation Layer)

#### 1. **ViewModel**
Cada tela tem seu ViewModel que:
- Gerencia o estado da UI (UiState)
- Executa operações assíncronas (Coroutines)
- Sobrevive a rotações de tela
- Não tem referências à View/Context

**Exemplo - HomeViewModel:**
```kotlin
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadData()
    }
}
```

**StateFlow:** Observable que emite o estado atual. A UI coleta e reage às mudanças.

#### 2. **UiState**
Data class que representa o estado completo da tela:

```kotlin
data class HomeUiState(
    val balance: Double = 0.0,
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val recentTransactions: List<TransactionEntity> = emptyList()
)
```

**Single Source of Truth:** Toda a UI é renderizada baseada nesse único objeto.

#### 3. **Screen (Composables)**
Funções @Composable que renderizam a UI baseada no UiState:

```kotlin
@Composable
fun HomeScreen(
    onAddTransactionClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    // Renderiza UI baseada no uiState
}
```

**Declarativo:** Similar ao React. Você descreve como a UI deve ser, não como mudá-la.

## 🔄 Fluxo de Dados Completo

### Exemplo: Adicionar uma Transação

```
1. Usuário clica em "Salvar"
   ↓
2. AddTransactionScreen chama viewModel.saveTransaction()
   ↓
3. AddTransactionViewModel valida os dados
   ↓
4. ViewModel chama repository.insertTransaction()
   ↓
5. Repository chama transactionDao.insertTransaction()
   ↓
6. Room insere no SQLite
   ↓
7. DAO emite novo Flow<List<TransactionEntity>>
   ↓
8. HomeViewModel coleta o Flow atualizado
   ↓
9. HomeViewModel atualiza o _uiState
   ↓
10. HomeScreen observa mudança no uiState
   ↓
11. Jetpack Compose recompõe apenas os Composables afetados
   ↓
12. UI atualizada automaticamente!
```

**Reatividade:** Todo o fluxo é reativo. Não é necessário "atualizar" a tela manualmente.

## 💉 Injeção de Dependência com Hilt

### AppModule.kt
```kotlin
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideOrynDatabase(app: Application): OrynDatabase {
        return Room.databaseBuilder(...)
    }
}
```

**O que Hilt faz:**
1. Cria a instância do banco uma única vez
2. Injeta automaticamente nos ViewModels
3. Gerencia o ciclo de vida
4. Facilita testes (pode injetar mocks)

### Por que Hilt?
- Menos boilerplate que Dagger puro
- Integração oficial com Android
- Padrão recomendado pela Google

## 🎨 Jetpack Compose

### Composables Principais

#### 1. **Stateful vs Stateless**
```kotlin
// Stateful (tem estado próprio)
@Composable
fun AddTransactionScreen(viewModel: AddTransactionViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
}

// Stateless (recebe tudo por parâmetro)
@Composable
fun TransactionItem(transaction: TransactionEntity, onDelete: () -> Unit) {
    // Sem estado interno
}
```

**Best Practice:** Componentes reutilizáveis devem ser stateless.

#### 2. **remember vs rememberSaveable**
```kotlin
var showDialog by remember { mutableStateOf(false) }  // Perde em rotação
var inputText by rememberSaveable { mutableStateOf("") }  // Sobrevive
```

#### 3. **LaunchedEffect**
```kotlin
LaunchedEffect(key1 = uiState.error) {
    if (uiState.error != null) {
        delay(3000)
        viewModel.clearError()
    }
}
```

**Side Effects:** Executa código com efeitos colaterais fora da composição.

## 🗄️ Room Database - Queries Avançadas

### Agregações
```kotlin
@Query("SELECT SUM(amount) FROM transactions WHERE type = :type")
fun getTotalByType(type: TransactionType): Flow<Double?>
```

### Agrupamento
```kotlin
@Query("""
    SELECT category, SUM(amount) as total 
    FROM transactions 
    WHERE type = 'EXPENSE' 
    GROUP BY category
""")
fun getExpensesByCategory(): Flow<Map<String, Double>>
```

### Por que Flow no Room?
- **Observável:** Atualiza automaticamente quando há mudanças
- **Assíncrono:** Queries executadas em background thread
- **Lifecycle-aware:** Cancela automaticamente quando não observado

## 📊 Gráfico de Pizza Customizado

### Canvas API
```kotlin
Canvas(modifier = Modifier.size(250.dp)) {
    var startAngle = -90f
    
    data.forEach { (_, value) ->
        val sweepAngle = (value / total) * 360f
        
        drawArc(
            color = color,
            startAngle = startAngle,
            sweepAngle = sweepAngle,
            useCenter = false,
            style = Stroke(width = strokeWidth)
        )
        
        startAngle += sweepAngle
    }
}
```

### Animação
```kotlin
val animatedProgress by animateFloatAsState(
    targetValue = if (animationPlayed) 1f else 0f,
    animationSpec = tween(
        durationMillis = 1000,
        easing = LinearOutSlowInEasing
    )
)
```

**Como funciona:**
1. Inicia em 0% (gráfico invisível)
2. Anima para 100% em 1 segundo
3. Usa easing suave (LinearOutSlowInEasing)

## 🧪 Testes (Estrutura Preparada)

### ViewModel Test Example
```kotlin
@Test
fun `saveTransaction with empty title should show error`() {
    // Given
    val viewModel = AddTransactionViewModel(fakeRepository)
    
    // When
    viewModel.saveTransaction()
    
    // Then
    assertEquals("O título não pode estar vazio", viewModel.uiState.value.error)
}
```

### Repository Test Example
```kotlin
@Test
fun `insertTransaction should add to database`() = runTest {
    // Given
    val transaction = TransactionEntity(...)
    
    // When
    repository.insertTransaction(transaction)
    
    // Then
    val all = repository.getAllTransactions().first()
    assertTrue(all.contains(transaction))
}
```

## 🚀 Performance

### Otimizações Implementadas

1. **LazyColumn em vez de Column**
   - Renderiza apenas itens visíveis
   - Recicla views (como RecyclerView)

2. **Flow em vez de LiveData**
   - Mais performático
   - Melhor suporte a Coroutines
   - Operadores funcionais (map, filter, combine)

3. **StateFlow vs MutableStateFlow**
   - StateFlow (público): Apenas leitura
   - MutableStateFlow (privado): Modificação apenas no ViewModel

4. **Stable Collections**
   - Data classes são estáveis por padrão
   - Compose otimiza recomposições

## 🔐 Segurança

### Boas Práticas Implementadas

1. **Sem hardcoded secrets**
   - Não há chaves de API
   - Banco local não requer autenticação

2. **Validação de entrada**
   - Checks de campos vazios
   - Validação de valores numéricos
   - Prevenção de SQL injection (Room usa prepared statements)

3. **ProGuard/R8 Ready**
   - Código pode ser ofuscado para release
   - Regras de keep para Room e Hilt já configuradas

## 📦 Build Types

### Debug vs Release

```kotlin
buildTypes {
    debug {
        // Sem minificação para debug rápido
    }
    release {
        isMinifyEnabled = true
        proguardFiles(...)
    }
}
```

## 🌐 Internacionalização (I18n)

### Estrutura Preparada
```xml
<!-- res/values/strings.xml (português) -->
<string name="app_name">ORYN</string>

<!-- res/values-en/strings.xml (inglês) -->
<string name="app_name">ORYN</string>
```

### Formatação de Moeda
```kotlin
NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
```

**Pronto para:** Adicionar outros locales sem refatoração.

## 📝 Convenções de Código

### Nomenclatura
- **Classes:** PascalCase (HomeViewModel)
- **Funções:** camelCase (loadData)
- **Composables:** PascalCase (HomeScreen)
- **Constantes:** UPPER_SNAKE_CASE

### Estrutura de Arquivos
```
feature/
├── FeatureScreen.kt     # UI
├── FeatureViewModel.kt  # Lógica
└── FeatureUiState.kt    # Estado (se complexo)
```

## 🔮 Roadmap Técnico

### Próximas Melhorias Técnicas

1. **DataStore para Preferences**
   - Substituir SharedPreferences
   - Salvar configurações do usuário

2. **WorkManager para Backup**
   - Backup automático agendado
   - Export de dados

3. **Paging 3**
   - Se houver muitas transações
   - Carregamento paginado

4. **Kotlin Multiplatform**
   - Compartilhar lógica com iOS
   - Repository e ViewModels multiplataforma

5. **Compose Multiplatform**
   - UI compartilhada Desktop/Web

---

**Documentação mantida por:** Desenvolvedor ORYN
**Última atualização:** Janeiro 2026
