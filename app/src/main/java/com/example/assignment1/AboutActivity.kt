package com.example.assignment1
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
//import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview


class AboutActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState : Bundle?){
        super.onCreate(savedInstanceState)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        setContent {
            AboutScreen()
        }
    }

    override fun onSupportNavigateUp(): Boolean{
        finish()
        return true
    }
}

@Composable
fun AboutScreen(){
    Surface {
        Text(
            text = "Koorosh Farvardin\nStudent ID: 101477772",
            style = MaterialTheme.typography.headlineSmall,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAboutScreen() {
    AboutScreen()
}