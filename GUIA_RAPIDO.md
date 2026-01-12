# 📖 Guia Rápido do ORYN

## 🚀 Primeiros Passos

### 1. Instalação
1. Abra o projeto no Android Studio
2. Aguarde a sincronização do Gradle
3. Clique em "Run" (▶️) ou pressione Shift+F10
4. Selecione um emulador ou dispositivo físico

### 2. Primeira Execução
O app abrirá na tela inicial (Dashboard) mostrando:
- Saldo zerado
- Mensagem "Nenhuma transação ainda!"
- Botão flutuante (+) para adicionar transação

## 📱 Como Usar

### ➕ Adicionar uma Transação

1. **Clique no botão flutuante (+)** na tela inicial
2. **Selecione o tipo:**
   - 💸 Despesa (vermelho) - para gastos
   - 💰 Receita (verde) - para ganhos
3. **Preencha os campos:**
   - **Descrição:** Ex: "Almoço no restaurante"
   - **Valor:** Digite apenas números (Ex: 45.50)
   - **Categoria:** Clique para selecionar da lista
   - **Data:** Automática (dia atual)
4. **Clique em "Salvar Transação"**
5. Você voltará para o Dashboard automaticamente

### 🏠 Dashboard (Tela Principal)

**Card de Saldo:**
- 💰 Saldo Total (verde/vermelho dependendo do valor)
- 📈 Total de Entradas (verde)
- 📉 Total de Saídas (vermelho)

**Lista de Transações:**
- Mostra as 5 transações mais recentes
- Cada item mostra: emoji da categoria, título, valor e data
- **⬅️ Deslize para a esquerda** para DELETAR uma transação

### 📊 Relatórios

1. **Clique no ícone de gráfico** no topo da tela
2. Veja o **gráfico de pizza animado** com suas despesas por categoria
3. Role para baixo para ver o **detalhamento** com:
   - Porcentagem de cada categoria
   - Valor total gasto em cada categoria
4. Dados do **mês atual**

## 💡 Dicas Úteis

### 💰 Formatação de Moeda
- Digite valores como: `50` ou `50.5` ou `50.50`
- O app formatará automaticamente para: **R$ 50,50**

### 🗑️ Deletar Transações
- Na tela inicial, **deslize uma transação para a esquerda**
- Aparecerá um fundo vermelho com ícone de lixeira
- Continue deslizando para confirmar a exclusão

### 📂 Categorias Disponíveis

**Despesas:**
- 🍔 Alimentação
- 🚗 Transporte  
- 🎮 Lazer
- ⚕️ Saúde
- 📚 Educação
- 🏠 Moradia
- 👕 Vestuário
- 📦 Outros

**Receitas:**
- 💼 Salário
- 💻 Freelance
- 📈 Investimentos
- 🎁 Presente
- 💰 Outros

## ⚠️ Validações

O app validará automaticamente:
- ✅ Título não pode estar vazio
- ✅ Valor deve ser maior que zero
- ✅ Categoria deve ser selecionada

Se houver erro, aparecerá uma mensagem vermelha na parte inferior da tela.

## 🎯 Fluxo Típico de Uso

### Exemplo 1: Registrar um Gasto
1. Abra o app → Tela Dashboard
2. Clique no botão (+)
3. Selecione "Despesa"
4. Título: "Café da manhã"
5. Valor: 15
6. Categoria: 🍔 Alimentação
7. Salvar → Voltar para Dashboard
8. Veja o saldo atualizado e a transação na lista

### Exemplo 2: Registrar Salário
1. Clique no botão (+)
2. Selecione "Receita"
3. Título: "Salário Março"
4. Valor: 3500
5. Categoria: 💼 Salário
6. Salvar → Saldo total aumentará

### Exemplo 3: Ver Relatórios
1. No Dashboard, clique no ícone de gráfico (topo direito)
2. Veja o gráfico com distribuição de despesas
3. Analise quanto você gastou em cada categoria
4. Volte com o botão de seta (topo esquerdo)

## 🔐 Privacidade

- ✅ Todos os dados ficam **apenas no seu dispositivo**
- ✅ Não há sincronização com nuvem
- ✅ Não há coleta de dados
- ✅ 100% offline e privado

## 🛠️ Solução de Problemas

### O app não abre?
- Certifique-se de ter Android 7.0+ (API 24)
- Reinstale o app

### Transações não aparecem?
- Verifique se você clicou em "Salvar"
- Volte para a tela inicial

### Gráfico não aparece?
- Adicione pelo menos uma despesa
- Os relatórios mostram apenas o mês atual

## 📞 Suporte

Este é um projeto de portfólio. Para dúvidas técnicas, consulte o arquivo `README.md`.

---

**Aproveite o ORYN para controlar suas finanças! 💰**
