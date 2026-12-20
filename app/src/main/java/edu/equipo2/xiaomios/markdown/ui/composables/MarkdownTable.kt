package edu.equipo2.xiaomios.markdown.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import edu.equipo2.xiaomios.markdown.parser.MarkdownBlock
import edu.equipo2.xiaomios.markdown.ui.BuildMarkdownString
import edu.equipo2.xiaomios.ui.theme.AccentColor
import edu.equipo2.xiaomios.ui.theme.NormalTextSize

@Composable
fun MarkdownTable(table: MarkdownBlock.Table) {
    Column(
        modifier = Modifier.fillMaxWidth().border(2.dp, AccentColor)
    ) {

        // Encabezado
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(AccentColor)
        ) {
            table.headings.forEach { th ->
                Text(
                    text = BuildMarkdownString(th),
                    modifier = Modifier
                        .weight(1f)
                        .padding(8.dp),
                    style = TextStyle(
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        fontSize = NormalTextSize
                    )
                )
            }
        }

        // Filas
        table.rows.forEach { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Max)
            ) {
                row.forEach { cell ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .border(
                                width = 1.dp,
                                color = AccentColor
                            )
                            .padding(8.dp)
                    ) {
                        Text(
                            text = BuildMarkdownString(cell),
                            modifier = Modifier.fillMaxWidth(),
                            style = TextStyle(
                                color = AccentColor,
                                fontSize = NormalTextSize
                            )
                        )
                    }
                }
            }
        }
    }
    Spacer(modifier=Modifier.padding(top=8.dp))
}