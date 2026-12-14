package cat.montilivi.xuleta.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.xuleta.dades.MIDES_PIZZA

/**
 * QUÉ ES: Selector segmentado en píldora.
 * SE USA: Elegir un tamaño o categoría.
 * ORIGEN: componibles-stateless / composables/SelectorPizza.kt
 */
@Composable
fun SelectorStateless(
    opcions: List<String>,
    seleccionat: String,
    onSeleccionatChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.surfaceVariant),
        verticalAlignment = Alignment.CenterVertically
    ) {
        opcions.forEach { opcio ->
            val esSeleccionat = opcio == seleccionat
            Text(
                text = opcio,
                color = if (esSeleccionat) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (esSeleccionat) FontWeight.Bold else FontWeight.Normal,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .background(
                        if (esSeleccionat) MaterialTheme.colorScheme.primary else Color.Transparent
                    )
                    .clickable { onSeleccionatChange(opcio) }
                    .padding(horizontal = 4.dp, vertical = 2.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SelectorStatelessPreview() {
    var seleccionat by remember { mutableStateOf(MIDES_PIZZA[1]) }
    SelectorStateless(
        opcions = MIDES_PIZZA,
        seleccionat = seleccionat,
        onSeleccionatChange = { seleccionat = it }
    )
}
