package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
    Column (
        modifier = Modifier.fillMaxSize().padding(26.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            val context= androidx.compose.ui.platform.LocalContext.current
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

