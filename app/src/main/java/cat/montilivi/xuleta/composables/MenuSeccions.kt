package cat.montilivi.xuleta.composables

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.xuleta.ui.theme.GrisClar
import cat.montilivi.xuleta.ui.theme.Pissarra
import cat.montilivi.xuleta.ui.theme.Taronja

/**
 * QUÉ ES: Menú de botones con scroll horizontal y el seleccionado resaltado.
 * SE USA: Pestañas o categorías.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici7
 */
@Composable
fun MenuSeccions(
    seccions: List<String>,
    seccioSeleccionada: Int,
    onSeccioSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        seccions.forEachIndexed { index, nom ->
            BotoMenuSeccio(
                text = nom,
                seleccionat = (index == seccioSeleccionada),
                onClick = { onSeccioSelected(index) }
            )
        }
    }
}

@Composable
fun BotoMenuSeccio(
    text: String,
    seleccionat: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (seleccionat) GrisClar else Taronja,
            contentColor = Pissarra
        ),
        shape = RoundedCornerShape(8.dp),
        modifier = modifier
    ) {
        Text(
            text = text.uppercase(),
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun BotoMenuSeccioDeseleccionatPreview() {
    BotoMenuSeccio(
        text = "Inici",
        seleccionat = false,
        onClick = {}
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun BotoMenuSeccioSeleccionatPreview() {
    BotoMenuSeccio(
        text = "Inici",
        seleccionat = true,
        onClick = {}
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun BotoMenuSeccioTextLlargPreview() {
    BotoMenuSeccio(
        text = "Secció amb un nom extremadament llarg",
        seleccionat = false,
        onClick = {}
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun MenuSeccionsPreview() {
    MenuSeccions(
        seccions = listOf("INICI", "ACTUALITAT", "ESPORTS", "ECONOMIA", "CULTURA", "OCI"),
        seccioSeleccionada = 0,
        onSeccioSelected = {}
    )
}
