package cat.montilivi.xuleta.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * QUÉ ES: Contador + / − con mínimo y máximo.
 * SE USA: Cantidades.
 * ORIGEN: componibles-stateless / composables/ComptadorPizzes.kt
 */
@Composable
fun ComptadorAmbLimits(
    valor: Int,
    onValorChange: (Int) -> Unit,
    minim: Int,
    maxim: Int,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(8.dp)
    val potSumar = valor < maxim
    val potRestar = valor > minim

    Row(
        modifier = modifier
            .clip(forma)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .border(2.dp, MaterialTheme.colorScheme.primary, forma)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = valor.toString(),
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(end = 8.dp)
        )
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            BotoComptador("+", potSumar) { onValorChange(valor + 1) }
            BotoComptador("−", potRestar) { onValorChange(valor - 1) }
        }
    }
}

@Composable
private fun BotoComptador(text: String, actiu: Boolean, onClick: () -> Unit) {
    Text(
        text = text,
        style = MaterialTheme.typography.headlineSmall,
        color = if (actiu) MaterialTheme.colorScheme.onPrimaryContainer
        else MaterialTheme.colorScheme.outlineVariant,
        modifier = Modifier
            .clickable(enabled = actiu, onClick = onClick)
            .padding(horizontal = 4.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun ComptadorAmbLimitsPreview() {
    var valor by remember { mutableStateOf(1) }
    ComptadorAmbLimits(
        valor = valor,
        onValorChange = { valor = it },
        minim = 1,
        maxim = 10
    )
}
