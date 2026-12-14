package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import cat.montilivi.examen.composables.CampEdat
import cat.montilivi.examen.dades.EtapaVida

/**
 * QUÉ ES: Edad con validación y botones de relleno rápido.
 * SE USA: Constantes, rangos y enum.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaEdat.kt
 */
const val EDAT_MINIMA = 0
const val EDAT_MAX_NEN = 12
const val EDAT_MAX_ADULT = 64
const val EDAT_MAXIMA = 150

fun errorEdatUsuari(edat: String): String? {
    if (edat.isEmpty()) return null
    val num = edat.toIntOrNull() ?: return "L'edat ha de ser un número enter"
    if (num !in EDAT_MINIMA..EDAT_MAXIMA) return "L'edat ha d'estar entre $EDAT_MINIMA i $EDAT_MAXIMA"
    return null
}

fun etapaVida(edat: String): EtapaVida? {
    if (errorEdatUsuari(edat) != null || edat.isEmpty()) return null
    val num = edat.toIntOrNull() ?: return null
    return when (num) {
        in EDAT_MINIMA..EDAT_MAX_NEN -> EtapaVida.NEN
        in (EDAT_MAX_NEN + 1)..EDAT_MAX_ADULT -> EtapaVida.ADULT
        in (EDAT_MAX_ADULT + 1)..EDAT_MAXIMA -> EtapaVida.ANCIA
        else -> null
    }
}

@Composable
fun PantallaEdat(modifier: Modifier = Modifier) {
    var edatText by rememberSaveable { mutableStateOf("") }

    val error = errorEdatUsuari(edatText)
    val etapa = etapaVida(edatText)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        CampEdat(
            edatText = edatText,
            onEdatChange = { edatText = it },
            etapa = etapa,
            error = error,
            modifier = Modifier.fillMaxWidth()
        )

        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Text(
            text = "Etapa: ${etapa?.nom ?: "Cap etapa"}",
            style = MaterialTheme.typography.bodyLarge
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { edatText = "5" }) {
                Text("5 anys")
            }
            Button(onClick = { edatText = "30" }) {
                Text("30 anys")
            }
            Button(onClick = { edatText = "80" }) {
                Text("80 anys")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaEdatPreview() {
    PantallaEdat()
}
