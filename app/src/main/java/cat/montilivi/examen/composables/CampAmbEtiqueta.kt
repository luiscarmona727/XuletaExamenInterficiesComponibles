package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.dades.colors

/**
 * QUÉ ES: Etiqueta + TextField stateless con máximo de 20 caracteres.
 * SE USA: Cuando el padre necesita leer y cambiar el texto.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici5
 */
@Composable
fun CampAmbEtiqueta(
    etiqueta: String,
    valor: String,
    onValorChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(text = etiqueta, color = Color.White, fontSize = 14.sp)
        TextField(
            value = valor,
            onValueChange = { if (it.length <= 20) onValorChange(it) },
            placeholder = { Text(hint, color = Color.Gray) },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF2B2B3F)
@Composable
fun CampAmbEtiquetaPreview() {
    CampAmbEtiqueta("Paraula", "", {}, "Paraula (max 20 lletres)")
}

@Preview(showBackground = true, backgroundColor = 0xFF2B2B3F)
@Composable
fun CampAmbEtiquetaPlePreview() {
    CampAmbEtiqueta("Traducció", "Sky blue and green", {}, "Paraula (max 20 lletres)")
}
