package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import cat.montilivi.examen.composables.BotoNumero
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Teclado de calculadora con pantalla arriba.
 * SE USA: Column/Row anidados repartidos con weight.
 * ORIGEN: introduccio-a-compose-1-2 / Exercici2
 */
@Composable
fun MaquetaCalculadora(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Fosc)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            modifier = Modifier
                .background(color= Pissarra)
                .fillMaxWidth(),
            textAlign = TextAlign.End,
            text="1.10",
            color = Taronja,
            fontSize = 8.em
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Column(
                modifier = Modifier.weight(3f).fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ){
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    BotoNumero("1", Modifier.weight(1f))
                    BotoNumero("2", Modifier.weight(1f))
                    BotoNumero("3", Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    BotoNumero("4", Modifier.weight(1f))
                    BotoNumero("5", Modifier.weight(1f))
                    BotoNumero("6", Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    BotoNumero("7", Modifier.weight(1f))
                    BotoNumero("8", Modifier.weight(1f))
                    BotoNumero("9", Modifier.weight(1f))
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    BotoNumero("0", Modifier.weight(1f))
                }
            }
            Column(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ){
                BotoNumero("C", Modifier.weight(1f).fillMaxWidth())
                BotoNumero("+", Modifier.weight(1f).fillMaxWidth())
                BotoNumero("=", Modifier.weight(1f).fillMaxWidth())
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaCalculadoraPreview(){
    ExamenTheme(){
        MaquetaCalculadora()
    }
}
