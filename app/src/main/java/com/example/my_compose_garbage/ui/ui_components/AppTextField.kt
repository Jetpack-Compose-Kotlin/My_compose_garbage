package com.example.my_compose_garbage.ui.ui_components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.my_compose_garbage.R

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    isError: Boolean = false,
    errorMessage: String? = null,
    singleLine: Boolean = true,
    leadingIcon: Int? = null,
    trailingIcon: Int? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    cornerRadius: Dp = 12.dp
) {

    val mediumGray = colorResource(id = R.color.mediumGray)
    val labelColor = colorResource(id = R.color.paint_green)


    Column(modifier = modifier) {

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = singleLine,
            isError = isError,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            leadingIcon = leadingIcon?.let {
                {
                    Icon(
                        painter = painterResource(id = it),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            trailingIcon = trailingIcon?.let {
                {
                    Icon(
                        painter = painterResource(id = it),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            },
            label = label?.let { { Text(it) } },
            placeholder = placeholder?.let { { Text(it) } },
            shape = RoundedCornerShape(cornerRadius),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = mediumGray,
                unfocusedBorderColor = mediumGray,
                disabledBorderColor = mediumGray,
                errorBorderColor = MaterialTheme.colorScheme.error,

                focusedLabelColor = labelColor,
                unfocusedLabelColor = labelColor,
                errorLabelColor = MaterialTheme.colorScheme.error,

                // Placeholder
                focusedPlaceholderColor = labelColor.copy(alpha = 0.5f),
                unfocusedPlaceholderColor = labelColor.copy(alpha = 0.5f),

                // Leading icon
                focusedLeadingIconColor = labelColor,
                unfocusedLeadingIconColor = labelColor.copy(alpha = 0.5f),

                focusedContainerColor = mediumGray.copy(alpha = 0.5f),
                unfocusedContainerColor = mediumGray,
                disabledContainerColor = mediumGray,
            )
        )

        if (isError && errorMessage != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

