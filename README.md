# 💰 ORYN - Rastreador de Finanças Pessoais

**Versão 3.0**

ORYN é um aplicativo Android moderno para controle de finanças pessoais, desenvolvido com as tecnologias mais recentes do ecossistema Android.

## 📱 Funcionalidades

### 🏠 Dashboard (Home)
- Visualização do saldo total (Receitas - Despesas)
- Card com resumo de entradas e saídas
- Lista das 5 transações mais recentes
- Swipe para deletar transações

### ➕ Adicionar Transação
- Formulário completo para cadastro de transações
- Seleção de tipo (Receita/Despesa)
- Categorias personalizadas com emojis
- Validação de campos
- Formatação automática de moeda

### 📊 Relatórios
- Gráfico de pizza animado mostrando despesas por categoria
- Dados do mês atual
- Detalhamento por categoria com porcentagens
- Total de despesas do mês

## 🛠️ Stack Tecnológica

### Linguagem e Framework
- **Kotlin** - Linguagem oficial do Android
- **Jetpack Compose** - UI moderna e declarativa (similar ao React)

### Arquitetura
- **MVVM** (Model-View-ViewModel)
- **Clean Architecture** com camadas bem definidas

### Banco de Dados
- **Room Database** (SQLite)
  - ✅ Totalmente gratuito
  - ✅ Funciona offline
  - ✅ Dados locais e privados
  - ✅ Sem custos de hospedagem

### Bibliotecas Principais
- **Hilt** - Injeção de dependência (padrão Google)
- **Coroutines & Flow** - Programação assíncrona
- **Navigation Compose** - Navegação entre telas
- **Material 3** - Design System moderno

### Gráficos
- **Canvas Compose** - Gráfico de pizza customizado com animações

## 📁 Estrutura do Projeto

```
com.example.oryn/
├── data/
│   ├── local/
│   │   ├── OrynDatabase.kt        # Configuração do Room
│   │   ├── TransactionDao.kt      # Queries SQL
│   │   └── Converters.kt          # Conversores de tipo
│   ├── model/
│   │   └── TransactionEntity.kt   # Modelo de dados
│   └── repository/
│       └── TransactionRepository.kt # Camada de acesso aos dados
├── di/
│   └── AppModule.kt               # Módulo de injeção de dependência
├── presentation/
│   ├── home/
│   │   ├── HomeScreen.kt          # Tela principal
│   │   └── HomeViewModel.kt       # Lógica da tela
│   ├── add_transaction/
│   │   ├── AddTransactionScreen.kt
│   │   └── AddTransactionViewModel.kt
│   ├── reports/
│   │   ├── ReportsScreen.kt       # Tela de relatórios
│   │   └── ReportsViewModel.kt
│   ├── navigation/
│   │   ├── Screen.kt              # Definição de rotas
│   │   └── NavGraph.kt            # Grafo de navegação
│   └── util/
│       ├── FormatUtil.kt          # Formatação de moeda/data
│       └── Categories.kt          # Categorias com emojis
├── ui/theme/
│   └── Theme.kt                   # Tema Material 3
├── MainActivity.kt                # Activity principal
└── OrynApplication.kt             # Classe Application
```

## 🎨 Categorias Disponíveis

### 💸 Despesas
- 🍔 Alimentação
- 🚗 Transporte
- 🎮 Lazer
- ⚕️ Saúde
- 📚 Educação
- 🏠 Moradia
- 👕 Vestuário
- 📦 Outros

### 💰 Receitas
- 💼 Salário
- 💻 Freelance
- 📈 Investimentos
- 🎁 Presente
- 💰 Outros

## 🚀 Como Executar

### Pré-requisitos
- Android Studio Hedgehog ou superior
- JDK 11 ou superior
- SDK Android 24+ (Android 7.0)

### Passos
1. Clone o repositório
2. Abra o projeto no Android Studio
3. Sincronize o Gradle
4. Execute o app em um emulador ou dispositivo físico

## 💡 Diferenciais Implementados

### ✅ Formatação de Moeda (Locale PT-BR)
- Todas as moedas exibidas como "R$ 1.200,50"
- Formatação automática de datas

### ✅ Swipe to Delete
- Deslize para a esquerda para deletar transações
- Feedback visual com ícone de lixeira

### ✅ Empty States
- Estados vazios bonitos e informativos
- Emojis grandes e mensagens amigáveis

### ✅ Gráfico Animado
- Animação suave ao carregar o gráfico
- Design de donut chart moderno

### ✅ UI/UX Moderna
- Material Design 3
- Cores semânticas (verde para receita, vermelho para despesa)
- Cards com elevação e bordas arredondadas
- Transições suaves

## 📊 Banco de Dados

### Estrutura da Tabela `transactions`
```sql
CREATE TABLE transactions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    amount REAL NOT NULL,
    type TEXT NOT NULL,  -- 'INCOME' ou 'EXPENSE'
    category TEXT NOT NULL,
    date INTEGER NOT NULL  -- Timestamp em milissegundos
);
```

### Queries Principais
- Listar todas as transações ordenadas por data
- Buscar 5 transações mais recentes
- Calcular total de receitas
- Calcular total de despesas
- Agrupar despesas por categoria (para o gráfico)

## 🔮 Possíveis Melhorias Futuras

- [ ] Filtros por período (semana, mês, ano)
- [ ] Múltiplas contas (carteira, banco, etc)
- [ ] Backup/Restore de dados
- [ ] Modo escuro
- [ ] Metas de gastos por categoria
- [ ] Notificações de lembretes
- [ ] Export para CSV/PDF
- [ ] Busca e filtros avançados

## 📝 Licença

Este projeto foi desenvolvido para fins educacionais e de portfólio.

## 👨‍💻 Desenvolvimento

**ArrowLab - Luis Roberto**  
**GitHub:** [PsyDucks2](https://github.com/PsyDucks2)

Desenvolvido como projeto de portfólio para demonstrar habilidades em:
- Desenvolvimento Android Nativo
- Arquitetura MVVM
- Jetpack Compose
- Room Database
- Injeção de Dependência
- Clean Code

---

**ORYN v3.0** - Seu controle financeiro pessoal 💰
