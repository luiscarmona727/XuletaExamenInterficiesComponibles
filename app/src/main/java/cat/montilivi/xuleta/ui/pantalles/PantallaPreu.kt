package cat.montilivi.xuleta.ui.pantalles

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
import cat.montilivi.xuleta.composables.CampPreu
import cat.montilivi.xuleta.dades.CategoriaPreu

/**
 * QUÉ ES: Precio con categoría, rebaja y borrado.
 * SE USA: Double, coma decimal y botón enabled.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaPreu.kt
 */
fun llegeixPreu(text: String): Double? {
    if (text.isEmpty()) return null
    val formatat = text.replace(',', '.')
    val valor = formatat.toDoubleOrNull() ?: return null
    if (valor < 0.0 || !valor.isFinite()) return null
    return valor
}

fun errorPreu(text: String): String? {
    if (text.isEmpty()) return null
    if (llegeixPreu(text) == null) return "Escriu un preu positiu, per exemple 12,50"
    return null
}

fun categoriaPreu(preu: Double): CategoriaPreu {
    return when {
        preu < 10.0 -> CategoriaPreu.BARAT
        preu <= 50.0 -> CategoriaPreu.NORMAL
        else -> CategoriaPreu.CAR
    }
}

@Composable
fun PantallaPreu(modifier: Modifier = Modifier) {
    var text by rememberSaveable { mutableStateOf("") }

    val preu = llegeixPreu(text)
    val error = errorPreu(text)
    val categoria = if (preu != null) categoriaPreu(preu) else null

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        CampPreu(
            text = text,
            onTextChange = { text = it },
            categoria = categoria,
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
            text = if (categoria != null) "Categoria: ${categoria.nom}" else "Escriu un preu",
            style = MaterialTheme.typography.bodyLarge
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    if (preu != null) {
                        text = "%.2f".format(preu / 2)
                    }
                },
                enabled = (preu != null)
            ) {
                Text("Rebaixa a la meitat")
            }

            Button(
                onClick = {
                    text = ""
                }
            ) {
                Text("Esborra")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPreuPreview() {
    PantallaPreu()
}
