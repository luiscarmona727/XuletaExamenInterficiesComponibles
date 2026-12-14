package cat.montilivi.xuleta.composables

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import cat.montilivi.xuleta.ui.theme.Pissarra
import cat.montilivi.xuleta.ui.theme.Taronja

/**
 * QUÉ ES: Botón cuadrado que llena su hueco.
 * SE USA: Teclados y rejillas; el tamaño se decide desde fuera con modifier.
 * ORIGEN: introduccio-a-compose-1-2 / Exercici2
 */
@Composable
fun BotoNumero(
    valor: String,
    modifier: Modifier = Modifier
){
    Button(
        onClick = {},
        modifier = modifier.fillMaxHeight(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Taronja,
            contentColor = Pissarra
        ),
        shape = RoundedCornerShape(8.dp),
    ){
        Text(
            text = valor,
            fontSize = 8.em
        )
    }
}
