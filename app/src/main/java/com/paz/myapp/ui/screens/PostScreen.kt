package com.paz.myapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.paz.myapp.viewmodel.PostViewModel
import com.paz.myapp.viewmodel.UiState

/**
 * PostScreen: muestra la lista de posts desde el ViewModel.
 *
 * Cambios respecto al ejemplo anterior:
 * - No usamos SmallTopAppBar ni CardDefaults (posibles incompatibilidades de versión).
 * - Usamos Surface + Text como "top bar" simple y compatible.
 * - Usamos 'by' para collectAsState() (import getValue) para evitar problemas de tipos.
 */

@Composable
fun PostScreen(
    viewModel: PostViewModel = viewModel()
) {
    // Usamos 'by' para obtener el valor actual del StateFlow como variable 'state'
    val state by viewModel.uiState.collectAsState()

    // Top bar simple hecha con Surface para evitar dependencias específicas de versiones
    Surface(modifier = Modifier.fillMaxWidth(), tonalElevation = 3.dp) {
        Box(modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp, horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(text = "Posts", style = MaterialTheme.typography.titleLarge)
        }
    }

    // Contenido principal
    Box(modifier = Modifier
        .fillMaxSize()
        .padding(top = 8.dp)) {

        when (val s = state) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                ) {
                    items(s.posts) { post ->
                        // Card simple sin CardDefaults (más compatible)
                        Card(modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = post.title, style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(text = post.body, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }

            is UiState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Error: ${s.message}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
