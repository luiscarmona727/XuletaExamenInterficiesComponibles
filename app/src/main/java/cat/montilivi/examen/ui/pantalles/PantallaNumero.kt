package cat.montilivi.examen.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import cat.montilivi.examen.composables.CampNumero

/**
 * QUÉ ES: Validación de un número de 1 a 100.
 * SE USA: Función de error + when.
 * ORIGEN: componibles-stateless / ui/pantalles/PantallaNumero.kt
 */
fun errorNumero(text: String): String? {
    if (text.isEmpty()) return null
    val num = text.toIntOrNull()
    if (num == null) return "Això no és un número enter"
    if(num==10) return "Error, el 10 no pot ser"
    if (num !in 1..100) return "El número ha d'estar entre 1 i 100"
    return null
}

@Composable
fun PantallaNumero(modifier: Modifier = Modifier) {
    var text by rememberSaveable { mutableStateOf("") }

    val errorMsg = errorNumero(text)
    val correcte: Boolean? = when {
        text.isEmpty() -> null
        errorMsg == null -> true
        else -> false
    }

    val explicacio = when {
        text.isEmpty() -> "Escriu un número de l'1 al 100"
        errorMsg != null -> errorMsg
        else -> "Número correcte: $text"
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        CampNumero(
            text = text,
            onTextChange = { text = it },
            label = "Número de l'1 al 100",
            correcte = correcte,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = explicacio,
            color = if (correcte == false) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.bodyLarge
        )

        Button(
            onClick = {
                text = (1..100).random().toString()
            }
        ) {
            Text("Número a l'atzar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaNumeroPreview() {
    PantallaNumero()
}
