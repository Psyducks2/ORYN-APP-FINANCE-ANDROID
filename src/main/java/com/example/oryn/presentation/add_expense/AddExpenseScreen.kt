package com.example.oryn.presentation.add_expense

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.oryn.data.model.PaymentMethod
import com.example.oryn.presentation.add_transaction.AddTransactionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(
    onBackClick: () -> Unit,
    onExpenseSaved: () -> Unit,
    viewModel: AddTransactionViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var installments by remember { mutableStateOf("1") }
    var selectedPaymentMethod by remember { mutableStateOf(PaymentMethod.CASH) }
    var isInstallment by remember { mutableStateOf(false) }
    
    // Definir tipo como EXPENSE automaticamente
    LaunchedEffect(Unit) {
        viewModel.onTypeChange(com.example.oryn.data.model.TransactionType.EXPENSE)
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text("Nova Despesa", fontWeight = FontWeight.Bold)
                        Text(
                            "Registre um gasto",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, "Voltar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF44336),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFFEBEE),
                            Color.White
                        )
                    )
                )
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF44336)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            "💳 Adicionar Despesa",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Registre seus gastos",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                    }
                    Icon(
                        Icons.Default.TrendingDown,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = Color.White.copy(alpha = 0.7f)
                    )
                }
            }
            
            // Valor
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "Valor da Despesa",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = uiState.amount,
                        onValueChange = { viewModel.onAmountChange(it) },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("R$ 0,00") },
                        leadingIcon = {
                            Icon(
                                Icons.Default.AttachMoney,
                                contentDescription = null,
                                tint = Color(0xFFF44336)
                            )
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFF44336),
                            focusedLabelColor = Color(0xFFF44336)
                        )
                    )
                }
            }
            
            // Descrição
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        "Descrição",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = uiState.title,
                        onValueChange = { viewModel.onTitleChange(it) },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Ex: Mercado, Gasolina, Conta de luz...") },
                        leadingIcon = {
                            Icon(Icons.Default.Description, contentDescription = null)
                        },
                        singleLine = true
                    )
                }
            }
            
            // Forma de Pagamento
            com.example.oryn.presentation.components.NeumorphicCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Forma de Pagamento",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                // Primeira linha: Dinheiro, Débito, Crédito
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PaymentMethod.values().take(3).forEach { method ->
                        com.example.oryn.presentation.components.ModernPaymentButton(
                            emoji = method.getEmoji(),
                            label = method.getDisplayName(),
                            isSelected = selectedPaymentMethod == method,
                            color = Color(0xFFF44336),
                            onClick = {
                                selectedPaymentMethod = method
                                isInstallment = method == PaymentMethod.CREDIT_CARD
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                // Segunda linha: PIX e Transferência
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PaymentMethod.values().drop(3).forEach { method ->
                        com.example.oryn.presentation.components.ModernPaymentButton(
                            emoji = method.getEmoji(),
                            label = method.getDisplayName(),
                            isSelected = selectedPaymentMethod == method,
                            color = Color(0xFFF44336),
                            onClick = {
                                selectedPaymentMethod = method
                                isInstallment = false
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
            
            // Parcelamento (se cartão de crédito)
            if (selectedPaymentMethod == PaymentMethod.CREDIT_CARD) {
                com.example.oryn.presentation.components.NeumorphicCard(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFFFF3E0)
                ) {
                    com.example.oryn.presentation.components.ModernSwitch(
                        checked = isInstallment,
                        onCheckedChange = { isInstallment = it },
                        label = "💳 Parcelamento"
                    )
                    
                    if (isInstallment) {
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedTextField(
                                value = installments,
                                onValueChange = { installments = it },
                                modifier = Modifier.fillMaxWidth(),
                                label = { Text("Número de Parcelas") },
                                placeholder = { Text("Ex: 12") },
                                leadingIcon = {
                                    Icon(Icons.Default.CreditCard, contentDescription = null)
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true
                            )
                            
                        val amount = uiState.amount.toDoubleOrNull() ?: 0.0
                        val installmentCount = installments.toIntOrNull() ?: 1
                        if (amount > 0 && installmentCount > 0) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = Color.White
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Valor da parcela:")
                                    Text(
                                        "R$ ${String.format("%.2f", amount / installmentCount)}",
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFF44336)
                                    )
                                }
                            }
                        }
                    }
                }
            }
            
            // Categoria
            com.example.oryn.presentation.components.NeumorphicCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Categoria",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                val expenseCategories = com.example.oryn.presentation.util.Categories.EXPENSE_CATEGORIES
                
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    expenseCategories.chunked(2).forEach { rowCategories ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowCategories.forEach { (name, emoji) ->
                                com.example.oryn.presentation.components.ModernCategoryChip(
                                    emoji = emoji,
                                    label = name,
                                    isSelected = uiState.category == name,
                                    color = Color(0xFFF44336),
                                    onClick = { viewModel.onCategoryChange(name) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
            
            // Mensagem de Erro
            if (uiState.error != null) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF44336).copy(alpha = 0.1f)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Default.Error, contentDescription = null, tint = Color(0xFFF44336))
                        Text(text = uiState.error!!, color = Color(0xFFC62828))
                    }
                }
            }
            
            // Botão Salvar
            com.example.oryn.presentation.components.GradientButton(
                text = "Salvar Despesa",
                icon = {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White
                    )
                },
                gradient = listOf(
                    Color(0xFFF44336),
                    Color(0xFFE91E63)
                ),
                onClick = { viewModel.saveTransaction(onExpenseSaved) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
