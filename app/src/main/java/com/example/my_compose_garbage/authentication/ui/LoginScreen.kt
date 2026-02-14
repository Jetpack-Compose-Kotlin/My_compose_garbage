package com.example.my_compose_garbage.authentication.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.my_compose_garbage.R
import androidx.core.content.pm.ShortcutInfoCompat
import com.example.my_compose_garbage.introduction.ui.IntroductionScreen
import com.example.my_compose_garbage.ui.theme.My_compose_garbageTheme
import com.example.my_compose_garbage.ui.ui_components.AppTextField
import com.example.my_compose_garbage.ui.ui_components.IconStandardButton
import com.example.my_compose_garbage.ui.ui_components.ImageAsset
import com.example.my_compose_garbage.ui.ui_components.SpaceHeight
import com.example.my_compose_garbage.ui.ui_components.SpaceWidth
import com.example.my_compose_garbage.ui.ui_components.SpanText

@Composable
fun LoginScreen(
    onHighlightedSignup: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        LoginBody(
            onHighlightedSignup = onHighlightedSignup
        )

    }
}

@Composable
fun  LoginBody(
    onHighlightedSignup: () -> Unit
) {
    val scrollState = rememberScrollState()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .verticalScroll(scrollState)
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.pd20)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            "Garbage Out",
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.paint_green),
            style = MaterialTheme.typography.headlineMedium
        )
        SpaceHeight(R.dimen.pd20)
        ImageAsset(R.drawable.rectangle_1)
        SpaceHeight(R.dimen.pd20)
        AppTextField(
            value = email,
            onValueChange = {email = it},
            label = "Email",
            placeholder = "email@email.com",
        )

        SpaceHeight(R.dimen.pd20)

        AppTextField(
            value = password,
            onValueChange = {password = it},
            label = "Password",
            placeholder = "xxxxxxxxxxx",
            trailingIcon = R.drawable.baseline_arrow_forward_ios_24
        )
        SpaceHeight(R.dimen.pd20)

        IconStandardButton(
            onClick = {},
            buttonText = R.string.login,
        )
        SpaceHeight(R.dimen.pd20)
        SpaceHeight(R.dimen.pd10)
        Row {
            ImageAsset(R.drawable.rectangle_1)
            SpaceWidth(R.dimen.pd20)
            ImageAsset(R.drawable.rectangle_1)
        }
        SpaceHeight(R.dimen.pd20)

        SpanText(
            primaryText = stringResource(R.string.are_you_new_here),
            highlightedText = " Signup",
            onHighlightedClick = onHighlightedSignup
        )


    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LoginScreenPreview() {
    My_compose_garbageTheme {
            LoginScreen(
                onHighlightedSignup = {}
            )
    }
}



