package com.example.my_compose_garbage.introduction.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.my_compose_garbage.R
import com.example.my_compose_garbage.ui.theme.My_compose_garbageTheme
import com.example.my_compose_garbage.ui.ui_components.BackgroundImage
import com.example.my_compose_garbage.ui.ui_components.GradientOverlay
import com.example.my_compose_garbage.ui.ui_components.IconStandardButton
import com.example.my_compose_garbage.ui.ui_components.SpaceHeight


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntroductionScreen(
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxSize()
    ) {
        BackgroundImage(R.drawable.garbage_man)
        GradientOverlay()
        GradientOverlay()
        IntroductionBody(
            onClick = onClick
        )
    }
}


@ExperimentalMaterial3Api
@Composable
fun IntroductionBody(
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.pd20))
            .windowInsetsPadding(WindowInsets.safeDrawing),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize(),
            Arrangement.Center,
            Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.rectangle_2),
                contentDescription = null,
                modifier = Modifier.height(100.dp)
                    .width(100.dp)
            )
            SpaceHeight(R.dimen.pd10)
            Text(
                stringResource(R.string.garbage_out),
                fontWeight = FontWeight.Bold,
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
            )
        }

        IconStandardButton(
            onClick = onClick,
            iconOrNot = true
        )
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun IntroductionScreenPreview() {
    My_compose_garbageTheme {
        IntroductionScreen(onClick = {})
    }
}
