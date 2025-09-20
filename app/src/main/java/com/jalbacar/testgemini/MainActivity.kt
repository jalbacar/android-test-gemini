package com.jalbacar.testgemini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
// Importa LoginScreen
import com.jalbacar.testgemini.ui.theme.TestGeminiTheme
import com.jalbacar.testgemini.views.LoginScreen // Añade esta línea

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestGeminiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Usa LoginScreen aquí y pasa el padding si es necesario
                    // LoginScreen se encargará de obtener su propio ViewModel
                    LoginScreen()
                }
            }
        }
    }
}

// El Composable Greeting y su Preview ya no son necesarios aquí si LoginScreen es la pantalla principal.
// Puedes eliminarlos o comentarlos si lo prefieres.
/*
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TestGeminiTheme {
        Greeting("Android")
    }
}
*/

