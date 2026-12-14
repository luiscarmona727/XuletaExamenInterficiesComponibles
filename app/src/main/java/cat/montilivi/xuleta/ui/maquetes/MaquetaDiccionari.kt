package cat.montilivi.xuleta.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.xuleta.R
import cat.montilivi.xuleta.composables.CampAmbEtiqueta
import cat.montilivi.xuleta.composables.ElementDiccionari
import cat.montilivi.xuleta.dades.entrades
import cat.montilivi.xuleta.ui.theme.Fosc
import cat.montilivi.xuleta.ui.theme.Pissarra
import cat.montilivi.xuleta.ui.theme.Taronja

/**
 * QUÉ ES: Lista: seleccionar un elemento, verlo en los campos y borrarlo (añadir y editar no están hechos).
 * SE USA: LazyColumn + estado + selección por id.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici5
 */
@Composable
fun MaquetaDiccionari() {
    // Llista immutable: per canviar-la, se'n crea una de nova.
    var entrades by remember { mutableStateOf(entrades) }
    // Selecció guardada com a id (null = cap seleccionat).
    var seleccionat by rememberSaveable { mutableStateOf<Int?>(null) }
    var paraula by rememberSaveable { mutableStateOf("") }
    var traduccio by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fosc)
            .systemBarsPadding()
    ) {
        // Fila superior: camps a l'esquerra, botó gran a la dreta
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(8.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                CampAmbEtiqueta(
                    etiqueta = stringResource(R.string.etiqueta_paraula),
                    valor = paraula,
                    onValorChange = { paraula = it },
                    hint = stringResource(R.string.hint_camp)
                )
                Spacer(Modifier.height(4.dp))
                CampAmbEtiqueta(
                    etiqueta = stringResource(R.string.etiqueta_traduccio),
                    valor = traduccio,
                    onValorChange = { traduccio = it },
                    hint = stringResource(R.string.hint_camp)
                )
            }
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = {
                    val id = seleccionat
                    if (id != null) {
                        entrades = entrades.filter { it.id != id } // llista nova
                        seleccionat = null
                        paraula = ""
                        traduccio = ""
                    }
                },
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Taronja,
                    contentColor = Pissarra
                ),
                modifier = Modifier
                    .width(120.dp)
                    .fillMaxHeight()
            ) {
                Text(stringResource(R.string.boto_esborra), fontSize = 20.sp)
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 8.dp)
                .background(Pissarra)
                .padding(8.dp)
        ) {
            Text(
                text = stringResource(R.string.titol_llista),
                color = Color.White,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            )
            LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                items(entrades, key = { it.id }) { entrada ->
                    ElementDiccionari(
                        entrada = entrada,
                        seleccionat = entrada.id == seleccionat,
                        onClick = {
                            if (seleccionat == entrada.id) {
                                seleccionat = null
                                paraula = ""
                                traduccio = ""
                            } else {
                                seleccionat = entrada.id
                                paraula = entrada.paraula
                                traduccio = entrada.traduccio
                            }
                        }
                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaDiccionariPreview() {
    MaquetaDiccionari()
}
