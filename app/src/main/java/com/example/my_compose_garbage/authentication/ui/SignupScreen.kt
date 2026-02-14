package com.example.my_compose_garbage.authentication.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.my_compose_garbage.R
import com.example.my_compose_garbage.ui.theme.My_compose_garbageTheme
import com.example.my_compose_garbage.ui.ui_components.AppTextField
import com.example.my_compose_garbage.ui.ui_components.IconStandardButton
import com.example.my_compose_garbage.ui.ui_components.ImageAsset
import com.example.my_compose_garbage.ui.ui_components.SpaceHeight
import com.example.my_compose_garbage.ui.ui_components.SpaceWidth
import com.example.my_compose_garbage.ui.ui_components.SpanText

@Composable
fun SignupScreen(
    onHighlightedLogin: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        SignupBody(
            onHighlightedLogin = onHighlightedLogin
        )
    }
}


@Composable
fun SignupBody(
    onHighlightedLogin: () -> Unit
) {
    val scrollState = rememberScrollState()

    var signupEmail by remember { mutableStateOf("") }
    var signupPassword by remember { mutableStateOf("") }
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }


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
            value = firstName,
            onValueChange = {firstName = it},
            label = "FirstName",
            placeholder = "Samuel",
        )

        SpaceHeight(R.dimen.pd20)
        AppTextField(
            value = lastName,
            onValueChange = {lastName = it},
            label = "LastName",
            placeholder = "Ali",
        )

        SpaceHeight(R.dimen.pd20)
        AppTextField(
            value = signupEmail,
            onValueChange = {signupEmail = it},
            label = "Email",
            placeholder = "email@email.com",
        )

        SpaceHeight(R.dimen.pd20)
        AppTextField(
            value = phoneNumber,
            onValueChange = {phoneNumber = it},
            label = "PhoneNumber",
            placeholder = "054 678 7689",
        )

        SpaceHeight(R.dimen.pd20)

        AppTextField(
            value = signupPassword,
            onValueChange = {signupPassword = it},
            label = "Password",
            placeholder = "xxxxxxxxxxx",
            trailingIcon = R.drawable.baseline_arrow_forward_ios_24
        )

        SpaceHeight(R.dimen.pd20)

        IconStandardButton(
            onClick = {},
            buttonText = R.string.signup,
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
            primaryText = stringResource(R.string.already_have_an_account),
            highlightedText = " Login",
            onHighlightedClick = onHighlightedLogin
        )


    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SignupScreenPreview() {
    My_compose_garbageTheme {
        SignupScreen(
            onHighlightedLogin = {}
        )
    }
}
