package com.example.my_compose_garbage.ui.ui_components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.my_compose_garbage.R

@Composable
fun IconStandardButton(
    onClick : () -> Unit,
    modifier: Modifier = Modifier,
    buttonText : Int = R.string.get_started,
    buttonIcon : Int = R.drawable.baseline_arrow_forward_ios_24,
    containerColor : Color = colorResource(id = R.color.paint_green),
    contentColor : Color = Color.White,
    tint : Color = Color.White,
    cornerRadius: Dp = 8.dp,
    iconOrNot: Boolean = false
) {
    Button(
        modifier = modifier.fillMaxWidth(),
        onClick = onClick,
        contentPadding = PaddingValues(12.dp),
        shape = RoundedCornerShape(cornerRadius),
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                stringResource(buttonText),
                style = MaterialTheme.typography.bodyLarge,
            )

            if (iconOrNot) {
                SpaceWidth(R.dimen.pd20)
                Icon(
                    painter = painterResource(id = buttonIcon),
                    contentDescription = "Get started",
                    tint = tint
                )
            }
        }
    }
}