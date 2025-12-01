package diaz.carlos.personajes.screens


import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun PersonajesScreen(
    viewModel: PersonajesViewModel = hiltViewModel()
) {
    val personajes by viewModel.state.collectAsState()

    LazyColumn {
        items(personajes) { personaje ->
            PersonajeCard(personaje)
        }
    }
}

