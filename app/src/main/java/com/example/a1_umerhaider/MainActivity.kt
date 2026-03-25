package com.example.a1_umerhaider

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.example.a1_umerhaider.ui.theme.A1_UmerHaiderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A1_UmerHaiderTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppContent(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppContent(modifier: Modifier = Modifier) {
    // State variables
    var selectedProduct by remember { mutableStateOf("Laptop - $800") }
    var quantity by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var emailReceipt by remember { mutableStateOf(false) }
    var receipt by remember { mutableStateOf("") }

    // Hard-coded products and prices
    val products = listOf("Laptop - $800", "Phone - $600", "Headphones - $50", "Monitor - $200")
    val productPrices = mapOf(
        "Laptop - $800" to 800,
        "Phone - $600" to 600,
        "Headphones - $50" to 50,
        "Monitor - $200" to 200
    )

    val context = LocalContext.current // Get the context here

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Text(text = "Umer Haider", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        // Dropdown for products
        Text(text = "Select a Product:")
        var expanded by remember { mutableStateOf(false) }
        Box(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
                Text(text = selectedProduct)
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                products.forEach { product ->
                    DropdownMenuItem(
                        text = { Text(text = product) },
                        onClick = {
                            selectedProduct = product
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Quantity input
        TextField(
            value = quantity,
            onValueChange = {
                // Allow only digits
                if (it.all { char -> char.isDigit() }) {
                    quantity = it
                } else {
                    Toast.makeText(context, "Only numeric input is allowed", Toast.LENGTH_SHORT).show()
                }
            },
            label = { Text("Enter Quantity") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Email input
        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Enter Email Address (Optional)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Email receipt switch
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Email Receipt:")
            Switch(
                checked = emailReceipt,
                onCheckedChange = { emailReceipt = it }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Calculate button
        Button(
            onClick = {
                if (quantity.isEmpty()) {
                    Toast.makeText(
                        context,
                        "Please enter a valid quantity.",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@Button
                }
                if (emailReceipt && email.isEmpty()) {
                    Toast.makeText(
                        context,
                        "Email address cannot be empty when receipt email is enabled.",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@Button
                }

                val qty = quantity.toInt()
                val price = productPrices[selectedProduct] ?: 0
                val totalPrice = price * qty
                val tax = totalPrice * 0.1
                val totalBill = totalPrice + tax

                receipt = """
                    Product: $selectedProduct
                    Quantity: $qty
                    Total Price: $totalPrice
                    Tax (10%): $tax
                    Total Bill: $totalBill
                """.trimIndent()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Calculate")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Receipt display
        Text(text = receipt)
    }
}


@Preview(showBackground = true)
@Composable
fun AppContentPreview() {
    A1_UmerHaiderTheme {
        AppContent()
    }
}
