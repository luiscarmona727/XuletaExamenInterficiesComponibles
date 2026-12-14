package cat.montilivi.examen.composables

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview

/**
 * QUÉ ES: Campo numérico con icono de correcto/incorrecto.
 * SE USA: trailingIcon e isError.
 * ORIGEN: componibles-stateless / composables/CampNumero.kt
 */
@Composable
fun CampNumero(
    text: String,
    onTextChange: (String) -> Unit,
    label: String,
    correcte: Boolean?,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = text,
        onValueChange = onTextChange,
        label = { Text(label) },
        isError = (correcte == false),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        trailingIcon = {
            when (correcte) {
                true -> Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "Número correcte",
                    tint = Color(0xFF4CAF50)
                )
                false -> Icon(
                    imageVector = Icons.Filled.Error,
                    contentDescription = "Número incorrecte",
                    tint = MaterialTheme.colorScheme.error
                )
                null -> {}
            }
        },
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun CampNumeroPreview() {
    CampNumero(
        text = "42",
        onTextChange = {},
        label = "Número de l'1 al 100",
        correcte = true
    )
}
