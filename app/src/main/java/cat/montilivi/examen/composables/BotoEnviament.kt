package cat.montilivi.examen.composables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja

/**
 * QUÉ ES: Botón ancho con los colores de la app.
 * SE USA: Confirmar / rechazar en formularios.
 * ORIGEN: introduccio-a-compose-1-2 / Exercici4
 */
@Composable
fun BotoEnviament(valor: String, modifier: Modifier = Modifier){
    Button(
        onClick = {},
        modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Taronja,
            contentColor = Pissarra
        ),
        shape = RoundedCornerShape(8.dp),
    ){
        Text(
            text = valor,
            fontSize = 4.em
        )
    }
}
