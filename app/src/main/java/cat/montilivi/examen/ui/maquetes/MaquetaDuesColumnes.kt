package cat.montilivi.examen.ui.maquetes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import cat.montilivi.examen.dades.articles
import cat.montilivi.examen.model.Article
import cat.montilivi.examen.ui.theme.Fosc
import cat.montilivi.examen.ui.theme.ExamenTheme

/**
 * QUÉ ES: Título y artículos en dos columnas con scroll.
 * SE USA: Row con dos Column de weight(1f) dentro de un verticalScroll.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici6
 */
@Composable
fun MaquetaDuesColumnes(
    llistaArticles: List<Article> = articles
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fosc)
            .systemBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(12.dp)
    ) {
        Text(
            text = stringResource(R.string.titol_dues_columnes),
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
        )

        DuesColumnesLayout(llistaArticles = llistaArticles)
    }
}

@Preview(showSystemUi = true)
@Composable
fun MaquetaDuesColumnesPreview() {
    ExamenTheme {
        MaquetaDuesColumnes()
    }
}
