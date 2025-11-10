package com.paz.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.paz.myapp.ui.theme.MyappTheme
import com.paz.myapp.ui.screens.PostScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Esto pone la UI a pantalla completa respetando áreas seguras (status bar, nav bar)
        enableEdgeToEdge()

        // Aquí "setContent" es donde ponemos la UI de Compose.
        setContent {
            MyappTheme {
                // Llamamos a la pantalla que mostrará los posts.
                // PostScreen debe existir en: com.paz.myapp.ui.screens.PostScreen
                PostScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainPreview() {
    MyappTheme {
        // Preview local: si PostScreen usa ViewModel puede fallar en preview.
        // Si da error, coméntala y crea una UI de preview simple.
        // Aquí la dejamos para que puedas ver cómo quedaría si funciona.
        PostScreen()
    }
}
