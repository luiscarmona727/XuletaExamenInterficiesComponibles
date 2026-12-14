package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.R
import cat.montilivi.examen.composables.DuesColumnesLayout
import cat.montilivi.examen.composables.MenuSeccions
import cat.montilivi.examen.dades.articles
import cat.montilivi.examen.model.Article
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Menú horizontal de secciones fijo y contenido con scroll.
 * SE USA: horizontalScroll + índice seleccionado guardado con rememberSaveable.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici7
 */
val seccionsResIds = listOf(
    R.string.menu_inici,
    R.string.menu_actualitat,
    R.string.menu_esports,
    R.string.menu_economia,
    R.string.menu_cultura,
    R.string.menu_oci,
)

@Composable
fun MaquetaMenuSeccions(
    llistaArticles: List<Article> = articles
) {
    var seccioSeleccionadaIndex by rememberSaveable { mutableIntStateOf(0) }
    val seccionsNoms = seccionsResIds.map { stringResource(it) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fosc)
            .systemBarsPadding()
    ) {
        Text(
            text = stringResource(R.string.titol_dues_columnes),
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 8.dp)
        )

        MenuSeccions(
            seccions = seccionsNoms,
            seccioSeleccionada = seccioSeleccionadaIndex,
            onSeccioSelected = { seccioSeleccionadaIndex = it }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            DuesColumnesLayout(llistaArticles = llistaArticles)
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaMenuSeccionsPreview() {
    ExamenTheme {
        MaquetaMenuSeccions()
    }
}
