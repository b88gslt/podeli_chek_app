package com.example.second_hm_android.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.second_hm_android.data.Calculation
import com.example.second_hm_android.viewmodel.SplitViewModel
import java.util.Locale

@Composable
fun ResultScreen(
    calcId: String,
    viewModel: SplitViewModel,
    onBackToEdit: () -> Unit,
    onNewCalculation: () -> Unit
) {
    val calculation = viewModel.getCalculation(calcId)
    
    if (calculation == null) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Расчёт не найден")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onNewCalculation) {
                Text("Новый расчёт")
            }
        }
        return
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "Результат",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        ResultCard(
            label = "Сумма чаевых",
            value = formatCurrency(calculation.tipAmount),
            emoji = "💵"
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        ResultCard(
            label = "Итого с чаевыми",
            value = formatCurrency(calculation.totalWithTip),
            emoji = "💰"
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        ResultCard(
            label = "На человека",
            value = formatCurrency(calculation.perPerson),
            emoji = "👤",
            isHighlighted = true
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Детали расчёта:",
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Счёт: ${formatCurrency(calculation.total)}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Чаевые: ${calculation.tipPercent.toInt()}%",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Людей: ${calculation.people}",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(
                onClick = onBackToEdit,
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp)
            ) {
                Text("Back to edit")
            }
            
            Button(
                onClick = onNewCalculation,
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text("New calculation")
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun ResultCard(
    label: String,
    value: String,
    emoji: String,
    isHighlighted: Boolean = false
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isHighlighted) 
                MaterialTheme.colorScheme.primaryContainer 
            else 
                MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isHighlighted) 4.dp else 2.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = emoji,
                fontSize = 32.sp
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column {
                Text(
                    text = label,
                    fontSize = 14.sp,
                    color = if (isHighlighted)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = value,
                    fontSize = if (isHighlighted) 28.sp else 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isHighlighted)
                        MaterialTheme.colorScheme.onPrimaryContainer
                    else
                        MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

private fun formatCurrency(amount: Double): String {
    return String.format(Locale.getDefault(), "%.2f ₽", amount)
}

@Preview(showBackground = true)
@Composable
fun ResultScreenPreview() {
    val viewModel = SplitViewModel()
    ResultScreen(
        calcId = "",
        viewModel = viewModel,
        onBackToEdit = {},
        onNewCalculation = {}
    )
}
