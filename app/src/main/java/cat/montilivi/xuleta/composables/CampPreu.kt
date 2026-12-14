package cat.montilivi.xuleta.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Euro
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.xuleta.dades.CategoriaPreu

/**
 * QUÉ ES: Campo decimal con 1-3 iconos de euro.
 * SE USA: KeyboardType.Decimal y repeat().
 * ORIGEN: componibles-stateless / composables/CampPreu.kt
 */
@Composable
fun CampPreu(
    text: String,
    onTextChange: (String) -> Unit,
    categoria: CategoriaPreu?,
    error: String?,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = onTextChange,
            label = { Text("Preu (euros)") },
            isError = (error != null),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.weight(1f)
        )

        if (categoria != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(categoria.simbols) { index ->
                    Icon(
                        imageVector = Icons.Filled.Euro,
                        contentDescription = if (index == 0) "Preu ${categoria.nom.lowercase()}" else null
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CampPreuPreview() {
    CampPreu(
        text = "37.50",
        onTextChange = {},
        categoria = CategoriaPreu.NORMAL,
        error = null
    )
}
