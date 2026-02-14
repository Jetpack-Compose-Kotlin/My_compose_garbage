package com.example.my_compose_garbage.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.my_compose_garbage.introduction.ui.IntroductionScreen
import com.example.my_compose_garbage.navigation.GarbageAppNavHost
import com.example.my_compose_garbage.ui.theme.My_compose_garbageTheme

@Composable
fun GarbageApp(modifier: Modifier) {
    GarbageAppNavHost(modifier = modifier)
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun GarbageAppPreview() {
    My_compose_garbageTheme {
        GarbageApp(modifier = Modifier)
    }
}