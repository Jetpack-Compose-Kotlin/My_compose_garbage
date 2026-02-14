package com.example.my_compose_garbage.ui.ui_components

import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.example.my_compose_garbage.R

@Composable
fun LeftSpanText() {
    Text(
        text = buildAnnotatedString {
            append("Don't have an account? ")

            withStyle(
                style = SpanStyle(
                    color = colorResource(R.color.darkGreen),
                    fontWeight = FontWeight.Bold
                )
            ) {
                append("Sign up")
            }
        },
        color = colorResource(R.color.paint_green)
    )
}

@Composable
fun SpanText(
    primaryText: String,
    highlightedText: String,
    modifier: Modifier = Modifier,
    primaryColor: Color = colorResource(R.color.paint_green),
    highlightedColor: Color = colorResource(R.color.darkGreen),
    primaryStyle: TextStyle = MaterialTheme.typography.bodyMedium,
    highlightedStyle: TextStyle = MaterialTheme.typography.bodyMedium.copy(
        fontWeight = FontWeight.Bold
    ),
    onHighlightedClick: () -> Unit = {}
) {

    val annotatedString = buildAnnotatedString {

        append(primaryText)

        pushStringAnnotation(
            tag = "HIGHLIGHT",
            annotation = "highlight"
        )

        withStyle(
            style = SpanStyle(
                color = highlightedColor,
                fontWeight = highlightedStyle.fontWeight
                    ?: FontWeight.Bold
            )
        ) {
            append(highlightedText)
        }

        pop()
    }

    ClickableText(
        text = annotatedString,
        modifier = modifier,
        style = primaryStyle.copy(color = primaryColor),
        onClick = { offset ->
            annotatedString
                .getStringAnnotations(
                    tag = "HIGHLIGHT",
                    start = offset,
                    end = offset
                )
                .firstOrNull()?.let {
                    onHighlightedClick()
                }
        }
    )
}
