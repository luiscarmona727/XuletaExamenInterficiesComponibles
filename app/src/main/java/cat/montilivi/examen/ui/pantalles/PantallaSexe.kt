package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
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
import cat.montilivi.examen.composables.SelectorSexeCaselles
import cat.montilivi.examen.composables.SelectorSexeSwitch
import cat.montilivi.examen.dades.Sexe

/**
 * QUÉ ES: Pantalla que comparte un mismo estado entre dos selectores.
 * SE USA: Ejemplo de state hoisting.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaSexe.kt
 */
@Composable
fun PantallaSexe(modifier: Modifier = Modifier) {
    var sexe by rememberSaveable { mutableStateOf(Sexe.DONA) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Amb caselles",
            style = MaterialTheme.typography.titleMedium
        )
        SelectorSexeCaselles(
            sexe = sexe,
            onSexeChange = { sexe = it }
        )

        HorizontalDivider()

        Text(
            text = "Amb interruptor",
            style = MaterialTheme.typography.titleMedium
        )
        SelectorSexeSwitch(
            sexe = sexe,
            onSexeChange = { sexe = it }
        )

        HorizontalDivider()

        Text(
            text = "Sexe seleccionat: ${sexe.nom}",
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = {
                sexe = if (sexe == Sexe.DONA) Sexe.HOME else Sexe.DONA
            }
        ) {
            Text("Canvia l'opció")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaSexePreview() {
    PantallaSexe()
}
