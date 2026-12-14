package cat.montilivi.xuleta.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Elderly
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.xuleta.dades.EtapaVida

/**
 * QUÉ ES: Campo numérico con icono según la etapa de vida.
 * SE USA: Validación + Icon que cambia con un when.
 * ORIGEN: componibles-stateless / composables/CampEdat.kt
 */
@Composable
fun CampEdat(
    edatText: String,
    onEdatChange: (String) -> Unit,
    etapa: EtapaVida?,
    error: String?,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            value = edatText,
            onValueChange = onEdatChange,
            label = { Text("Edat") },
            isError = (error != null),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.weight(1f)
        )

        if (etapa != null) {
            val icon = when (etapa) {
                EtapaVida.NEN -> Icons.Filled.ChildCare
                EtapaVida.ADULT -> Icons.Filled.Person
                EtapaVida.ANCIA -> Icons.Filled.Elderly
            }
            Icon(
                imageVector = icon,
                contentDescription = etapa.nom,
                modifier = Modifier.size(64.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CampEdatPreview() {
    CampEdat(
        edatText = "80",
        onEdatChange = {},
        etapa = EtapaVida.ANCIA,
        error = null
    )
}
