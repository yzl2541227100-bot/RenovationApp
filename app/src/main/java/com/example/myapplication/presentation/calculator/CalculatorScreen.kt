package com.example.myapplication.presentation.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "购房计算器",
                style = MaterialTheme.typography.headlineMedium
            )
        }
        
        item {
            OutlinedTextField(
                value = state.totalPrice,
                onValueChange = { viewModel.updateTotalPrice(it) },
                label = { Text("房屋总价（元）") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        item {
            OutlinedTextField(
                value = state.downPaymentRatio,
                onValueChange = { viewModel.updateDownPaymentRatio(it) },
                label = { Text("首付比例（%）") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        item {
            OutlinedTextField(
                value = state.loanYears,
                onValueChange = { viewModel.updateLoanYears(it) },
                label = { Text("贷款年限") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        item {
            OutlinedTextField(
                value = state.interestRate,
                onValueChange = { viewModel.updateInterestRate(it) },
                label = { Text("贷款利率（%）") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        item {
            Button(
                onClick = { viewModel.calculate() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("计算")
            }
        }
        
        state.result?.let { result ->
            item {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "计算结果",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("月供：¥%.2f".format(result.monthlyPayment))
                        Text("总利息：¥%.2f".format(result.totalInterest))
                        Text("还款总额：¥%.2f".format(result.totalPayment))
                    }
                }
            }
        }
    }
}
