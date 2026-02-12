package com.example.alcometer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import com.example.alcometer.ui.theme.AlcometerTheme
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.font.FontWeight
import java.text.DecimalFormat


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AlcometerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Alcometer(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Alcometer( modifier: Modifier = Modifier) {
    var weightInput by remember {mutableStateOf("")}
    var female by remember {mutableStateOf(true)}
    var bottles by remember { mutableFloatStateOf(0.0f) }
    var hours by remember {mutableFloatStateOf(0.0f)}
    var result by remember {mutableFloatStateOf(0.0f)}
    Column (
        modifier= modifier.padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        Text(
            text = "Alcometer",
            modifier = modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
            fontSize = 34.sp
        )
        WeightField(weightInput = weightInput, onValueChange = {weightInput = it})
        GenderChoice(female, setGenderFemale = {female = it})
        BottlesList (onClick = {bottles = it})
        HoursList (onClick = {hours = it })
        Text(
            text = result.toString(),
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp
        )
        CalcButton(
            bottles = bottles,
            hours = hours,
            weightInput = weightInput,
            female = female,
            onResult = { result = it })
    }

}
@Composable
fun WeightField(weightInput: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = weightInput,
        onValueChange = onValueChange,
        label={ Text("Enter weight")},
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}

@Composable
fun GenderChoice(female: Boolean, setGenderFemale: (Boolean)-> Unit){
    Column{
        Row(
            verticalAlignment = Alignment.CenterVertically
        ){
            RadioButton (
                selected = !female,
                onClick = {setGenderFemale(false)}
            )
            Text(text = "Male")
        }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ){
            RadioButton (
                selected = female,
                onClick = {setGenderFemale(true)}
            )
            Text(text = "Female")
        }
    }
}
@Composable
fun BottlesList(onClick: (Float) -> Unit) {
    var expanded by remember {mutableStateOf(false)}
    var selectedBottles by remember {mutableStateOf("0")}
    var bottlesFieldSize by remember { mutableStateOf(Size.Zero) }
    val items = listOf("0", "1", "2", "3", "4", "5")

    val icon = if (expanded)
        Icons.Filled.KeyboardArrowUp
    else
        Icons.Filled.KeyboardArrowDown

    Column {
        OutlinedTextField(
            readOnly = true,
            value = selectedBottles,
            onValueChange = {selectedBottles = it},
            modifier = Modifier.fillMaxWidth()
                .onGloballyPositioned {coordinates -> bottlesFieldSize = coordinates.size.toSize()},
            label = {Text("Select bottles")},
            trailingIcon = {
                Icon(
                    imageVector = icon,
                    contentDescription = "Select bottles",
                    modifier = Modifier.clickable { expanded = !expanded }
                )
            }

        )
        DropdownMenu (
            expanded = expanded,
            onDismissRequest = {expanded = false},
            modifier=Modifier.fillMaxWidth()
        ){
            items.forEach{ item ->
                val amount: Float = when(item) {
                    "0" -> 0.0f
                    "1" -> 1.0f
                    "2" -> 2.0f
                    "3" -> 3.0f
                    "4" -> 4.0f
                    "5" -> 5.0f
                    else -> 0.0f
                }

                DropdownMenuItem(
                    text = {Text(item)},
                    onClick = {onClick(amount)
                    selectedBottles = item
                    expanded = false}
                )
            }

        }
    }
}

@Composable
fun HoursList(onClick: (Float) -> Unit) {
    var expanded by remember {mutableStateOf(false)}
    var selectedHours by remember {mutableStateOf("0")}
    var hoursFieldSize by remember { mutableStateOf(Size.Zero) }
    val items = listOf("0", "0.5", "1", "1.5", "2", "2.5")

    val icon = if (expanded)
        Icons.Filled.KeyboardArrowUp
    else
        Icons.Filled.KeyboardArrowDown

    Column {
        OutlinedTextField(
            readOnly = true,
            value = selectedHours,
            onValueChange = {selectedHours = it},
            modifier = Modifier.fillMaxWidth()
                .onGloballyPositioned {coordinates -> hoursFieldSize = coordinates.size.toSize()},
            label = {Text("Select hours")},
            trailingIcon = {
                Icon(
                    imageVector = icon,
                    contentDescription = "Select hours",
                    modifier = Modifier.clickable { expanded = !expanded }
                )
            }

        )
        DropdownMenu (
            expanded = expanded,
            onDismissRequest = {expanded = false},
            modifier=Modifier.fillMaxWidth()
        ){
            items.forEach{ item ->
                val amount: Float = when(item) {
                    "0" -> 0.0f
                    "0.5" -> 0.5f
                    "1" -> 1.0f
                    "1.5" -> 1.5f
                    "2" -> 2.0f
                    "2.5" -> 2.5f
                    else -> 0.0f
                }

                DropdownMenuItem(
                    text = {Text(item)},
                    onClick = {onClick(amount)
                        selectedHours = item
                        expanded = false}
                )
            }

        }
    }
}

@Composable
fun CalcButton(
    bottles: Float,
    hours: Float,
    weightInput: String,
    female: Boolean,
    onResult: (Float) -> Unit
) {
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            val weight = weightInput.toFloatOrNull()

            if (weight != null && weight > 0) {
                val bac = calculateBAC(
                    bottles = bottles,
                    weightKg = weight,
                    hours = hours,
                    female = female
                )
                onResult(bac)
            }
        }
    ) {
        Text("CALCULATE")
    }
}
fun calculateBAC(
    bottles: Float,
    weightKg: Float,
    hours: Float,
    female: Boolean
): Float {

    val litres = bottles * 0.33f
    val grams = litres * 8f * 4.5f
    val burning = weightKg / 10f
    val gramsLeft = (grams - burning * hours).coerceAtLeast(0f)

    val bodyWaterFactor = if (female) 0.6f else 0.7f

    val result = gramsLeft / (weightKg * bodyWaterFactor)

    val formatter = DecimalFormat("0.00")
    val resultFormatted = formatter.format(result)
    return resultFormatted.toFloat()
}
