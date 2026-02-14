package com.example.my_compose_garbage.ui.ui_components

import android.provider.MediaStore
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


@Composable
fun ImageAsset(
    @DrawableRes imageRes: Int,
    contentDescription: String? = null,
    size: Dp = 100.dp
) {
    Image(
        painter = painterResource(imageRes),
        contentDescription = contentDescription,
        modifier = Modifier
            .height(size)
            .width(size)
    )
}