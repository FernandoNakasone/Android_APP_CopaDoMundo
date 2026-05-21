package com.github.FernandoNakasone.copadomundo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.github.FernandoNakasone.copadomundo.ui.screens.CopaDoMundoScreen
import com.github.FernandoNakasone.copadomundo.ui.theme.CopaDoMundoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CopaDoMundoTheme {
                CopaDoMundoScreen()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CopaDoMundoTheme {
        CopaDoMundoScreen()
    }
}