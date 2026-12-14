package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.composables.SliderNivellAngles
import cat.montilivi.examen.dades.NivellAngles

/**
 * QUÉ ES: Slider + texto explicativo + botón.
 * SE USA: Estado enum.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaNivellAngles.kt
 */
@Composable
fun PantallaNivellAngles(modifier: Modifier = Modifier) {
    var nivell by rememberSaveable { mutableStateOf(NivellAngles.BAIX) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Quin és el teu nivell d'anglès?",
            style = MaterialTheme.typography.titleLarge
        )

        SliderNivellAngles(
            nivell = nivell,
            onNivellChange = { nivell = it }
        )

        Text(
            text = "Nivell: ${nivell.nom}",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = nivell.descripcio,
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = {
                nivell = NivellAngles.ALT
            }
        ) {
            Text("He aprovat l'examen")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaNivellAnglesPreview() {
    PantallaNivellAngles()
}
