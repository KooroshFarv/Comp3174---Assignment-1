package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.assignment1.ui.theme.Assignment1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment1Theme {
                Surface(modifier = Modifier.fillMaxSize()){
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    var hours by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("")}
    var taxrate by remember { mutableStateOf("")}

    var pay by remember { mutableStateOf(0.0)}
    var overtimePay by remember { mutableStateOf(0.0)}
    var totalPay by remember { mutableStateOf(0.0)}
    var tax by remember { mutableStateOf(0.0)}

    val context = androidx.compose.ui.platform.LocalContext.current
    Column (
        modifier = Modifier.fillMaxSize().padding(26.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome",
            style = MaterialTheme.typography.headlineSmall
        )
        OutlinedTextField(
            value = hours,
            onValueChange = {hours = it},
            label = { Text("Worked Hourly")},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = rate,
            onValueChange = { rate = it},
            label = { Text("Rate Hourly")},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = taxrate,
            onValueChange = { taxrate = it},
            label = { Text("Rate Tax")},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val h = hours.toDoubleOrNull() ?: 0.0
                val r = rate.toDoubleOrNull() ?: 0.0
                val t = taxrate.toDoubleOrNull() ?: 0.0

                if(h < 40){
                    pay = h * r
                    overtimePay = 0.0
                } else {
                    pay = 40 * r
                    overtimePay = (h - 40) * r * 1.5
                }
                totalPay = pay + overtimePay
                tax = pay * ( t / 100)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculate")
        }
        Spacer(modifier = Modifier.height(30.dp))

        Text("pay: ${"%.2f".format(pay)}")
        Text("overtime pay: ${"%.2f".format(overtimePay)}")
        Text("Total Pay: ${"%.2f".format(totalPay)}")
        Text("Tax: ${"%.2f".format(tax)}")

        Spacer(modifier = Modifier.height(30.dp))

        Button(onClick = {
            context.startActivity(Intent(context, AboutActivity::class.java))
        }) {
            Text("About")
        }

    }


}

@Preview(showBackground = true)
@Composable

fun MainScreenPreview() {
    Assignment1Theme {
        MainScreen()
    }
}

