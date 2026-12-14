package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.GrisClar
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Tres botones iguales en una fila centrada.
 * SE USA: Box centrado + Row + weight(1f).
 * ORIGEN: introduccio-a-compose-1-2 / Exercici1
 */
@Composable
fun MaquetaFilaBotons() {
    Box(
        modifier = Modifier
            .padding(32.dp)
            .background(
                color = Fosc
            )
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Row(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .background(GrisClar),
            verticalAlignment= Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick={},
                colors= ButtonDefaults.buttonColors(
                    containerColor = Taronja,
                    contentColor = Pissarra
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                modifier = Modifier
                    .padding(4.dp)
                    .weight(1F)
            ) {
                Text(
                    text="Primer Botó",
                    textAlign = TextAlign.Center
                )
            }
            Button(
                onClick={},
                colors= ButtonDefaults.buttonColors(
                    containerColor = Taronja,
                    contentColor = Pissarra
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                modifier = Modifier
                    .padding(4.dp)
                    .weight(1F)
            ) {
                Text(
                    text="Segon Botó",
                    textAlign = TextAlign.Center
                )
            }
            Button(
                onClick={},
                colors= ButtonDefaults.buttonColors(
                    containerColor = Taronja,
                    contentColor = Pissarra
                ),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp),
                modifier = Modifier
                    .padding(4.dp)
                    .weight(1F)
            ) {
                Text(
                    text="Tercer Botó",
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaFilaBotonsPreview(){
    ExamenTheme(){
        MaquetaFilaBotons()
    }
}
