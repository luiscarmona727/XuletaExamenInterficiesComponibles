package cat.montilivi.examen.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.montilivi.examen.dades.articles
import cat.montilivi.examen.model.Article
import cat.montilivi.examen.ui.theme.GrisClar
import cat.montilivi.examen.ui.theme.Pissarra
import cat.montilivi.examen.ui.theme.Taronja

/**
 * QUÉ ES: Artículo, columna de artículos y reparto en dos columnas.
 * SE USA: Noticias, blogs, catálogos de texto.
 * ORIGEN: introduccio-a-compose-2-2 / Exercici6
 */
@Composable
fun DuesColumnesLayout(
    llistaArticles: List<Article>,
    modifier: Modifier = Modifier
) {
    val meitat = llistaArticles.size / 2
    val articlesEsquerra = llistaArticles.take(meitat)
    val articlesDreta = llistaArticles.drop(meitat)

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        ColumnaArticles(
            articles = articlesEsquerra,
            modifier = Modifier.weight(1f)
        )
        ColumnaArticles(
            articles = articlesDreta,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun ColumnaArticles(
    articles: List<Article>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(color = Pissarra, shape = RoundedCornerShape(4.dp))
            .padding(10.dp)
    ) {
        if (articles.isEmpty()) {
            Text(
                text = "Sense articles",
                color = GrisClar,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        } else {
            articles.forEachIndexed { index, article ->
                ElementArticle(article = article)
                if (index < articles.lastIndex) {
                    Text(
                        text = "--------------------",
                        color = Taronja,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ElementArticle(
    article: Article,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = article.titol,
            color = Taronja,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = article.text,
            color = Color.White,
            fontSize = 14.sp,
            lineHeight = 18.sp
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF4F5D75)
@Composable
fun ElementArticlePreview() {
    ElementArticle(
        article = Article(
            id = 1,
            titol = "ARTICLE 1",
            text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor."
        )
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF4F5D75)
@Composable
fun ElementArticleTextLlargPreview() {
    ElementArticle(
        article = Article(
            id = 99,
            titol = "ARTICLE AMB TEXT MOLT LLARG",
            text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur."
        )
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun ColumnaArticlesPreview() {
    ColumnaArticles(
        articles = articles.take(3)
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF2D3142)
@Composable
fun ColumnaArticlesBuidaPreview() {
    ColumnaArticles(
        articles = emptyList()
    )
}
