package cat.montilivi.xuleta.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.xuleta.dades.entrades
import cat.montilivi.xuleta.model.Diccionari
import cat.montilivi.xuleta.ui.theme.Fosc

/**
 * QUÉ ES: Fila de lista pulsable con color y borde al seleccionarse.
 * SE USA: Elemento de un LazyColumn.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici5
 */
@Composable
fun ElementDiccionari(
    entrada: Diccionari,
    seleccionat: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(4.dp)
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .clip(forma)
            .background(entrada.color)
            .then(
                if (seleccionat) Modifier.border(3.dp, Color.White, forma)
                else Modifier
            )
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp)
    ) {
        Text(
            text = entrada.paraula,
            color = Fosc,
            fontSize = 22.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ElementDiccionariPreview() {
    ElementDiccionari(entrades[3], seleccionat = false, onClick = {})
}

@Preview(showBackground = true)
@Composable
fun ElementDiccionariSeleccionatPreview() {
    ElementDiccionari(entrades[3], seleccionat = true, onClick = {})
}

@Preview(showBackground = true)
@Composable
fun ElementDiccionariTextLlargPreview() {
    ElementDiccionari(
        Diccionari(id = 99, paraula = "Text llarg de proba a veure que surt d'aqui, realment no tinc clar quant de llarg ha de ser aquest text pero bueno, seguirem, escrivint fins que se m'acabin les idees la veritat", traduccio = "x", color = Color(0xFFFFABE1)),
        seleccionat = false,
        onClick = {}
    )
}
