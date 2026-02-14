package com.example.my_compose_garbage.ui.ui_components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import com.example.my_compose_garbage.R

@Composable
fun SpaceHeight(
    heightId : Int
) {
    Spacer(modifier = Modifier.height(
        height = dimensionResource(id = heightId)
    ))
}

@Composable
fun  SpaceWidth(
    widthId : Int
) {
    Spacer(modifier = Modifier.width(
        width = dimensionResource(id = widthId)
    ))
}