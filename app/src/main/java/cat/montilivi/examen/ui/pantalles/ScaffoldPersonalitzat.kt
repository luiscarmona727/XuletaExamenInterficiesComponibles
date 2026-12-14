package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable

/**
 * QUÉ ES: Scaffold reutilizable con TopAppBar.
 * SE USA: Recibe composables como parámetro (slots).
 * ORIGEN: componibles-stateless / ui/pantalles/ScaffoldPersonalitzat.kt
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(titol: String) {
    TopAppBar(
        title = { Text(titol) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

@Composable
fun ScaffoldPersonalitzat(
    barraNavegacio: @Composable () -> Unit,
    contingut: @Composable (padding: PaddingValues) -> Unit
) {
    Scaffold(
        topBar = barraNavegacio,
    ) { padding ->
        contingut(padding)
    }
}
