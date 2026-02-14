package com.example.my_compose_garbage.ui.ui_components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.my_compose_garbage.R

@Composable
fun BackgroundImage(backgroundImage: Int) {
    Image(
        painter = painterResource(id = backgroundImage),
        contentDescription = stringResource(R.string.background_image),
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .fillMaxSize()
    )
}
