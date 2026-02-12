package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.costofelectricity.ui.theme.CostOfElectricityTheme
import java.text.DecimalFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CostOfElectricityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CostOfElectricity(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CostOfElectricity(modifier: Modifier = Modifier) {
    var consumptionInput: String by remember { mutableStateOf("") }
    var priceInput: Float by remember { mutableFloatStateOf(0f) }
    var taxInput by remember { mutableStateOf(false) }
    var taxRate :Float by remember {mutableFloatStateOf(0.24f)}
    
    val consumption = consumptionInput.toIntOrNull() ?: 0
    val cost = if (consumption > 0 && priceInput > 0 ) consumption * priceInput else 0.0
    val totalCost = if (!taxInput) cost.toFloat() + (cost.toFloat() * taxRate) else cost.toFloat() + (cost.toFloat() * 0.1f)
    val formatter = DecimalFormat("0.00")
    val totalCostFormatted = formatter.format(totalCost)
    Column (
        modifier = modifier.padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Cost of electricity",
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = consumptionInput,
            onValueChange = { consumptionInput = it },
            label = { Text("Consumption in kWh") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Text(text = "Price/kWh ${"%.2f".format(priceInput)}")

        Slider(
            value = priceInput,
            onValueChange = { priceInput = it },
            valueRange = 0f..1f,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = taxInput,
                onCheckedChange = { taxInput = it }
            )
            Text(text = "VAT 10%")
        }
        Surface(
            modifier = Modifier.padding(8.dp).align(Alignment.CenterHorizontally),
            color = MaterialTheme.colorScheme.primary,
        ) {
            Text(
                text = "$totalCostFormatted €",
                modifier = Modifier.padding(8.dp))
        }

    }

}

@Preview(showBackground = true)
@Composable
fun CostOfElectricityPreview() {
    CostOfElectricityTheme {
        CostOfElectricity()
    }
}