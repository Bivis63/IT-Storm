package com.example.lesson1.ui.theme.login

import android.content.Context
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.lesson1.R
import com.example.lesson1.ui.theme.LabelColor
import com.example.lesson1.ui.theme.CursorColor
import com.example.lesson1.ui.theme.IndicatorColor
import com.example.lesson1.ui.theme.InputTextColor
import com.example.lesson1.ui.theme.RedError
import com.example.lesson1.ui.theme.TextFieldContainerColor

@Composable
fun LoginTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isError: Boolean,
    isLoginFailed: Boolean,
    errorMessage: String,
    context: Context
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
        colors = TextFieldDefaults.colors(
            focusedTextColor = InputTextColor,
            unfocusedTextColor = InputTextColor,
            cursorColor = CursorColor,
            unfocusedLabelColor = LabelColor,
            focusedLabelColor = LabelColor,
            focusedIndicatorColor = if (isError) RedError else IndicatorColor,
            unfocusedIndicatorColor = IndicatorColor,
            focusedContainerColor = TextFieldContainerColor,
            unfocusedContainerColor = TextFieldContainerColor
        ),
        supportingText = {
            if (isError) Text(errorMessage, color = RedError)
            if (isLoginFailed) {
                Text(
                    text = context.getString(R.string.invalid_login),
                    color = RedError,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    )
}

@Composable
fun PasswordTextField(
    value: String,
    onValueChange: (String) -> Unit,
    isError: Boolean,
    context: Context
) {
    var passwordVisible by remember { mutableStateOf(false) }

    TextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(context.getString(R.string.password)) },
        singleLine = true,
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password
        ),
        trailingIcon = {
            if (value.isNotEmpty()) {
                val image = if (passwordVisible)
                    painterResource(id = R.drawable.ic_visibility)
                else painterResource(id = R.drawable.ic_visibility_off)

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        painter = image,
                        contentDescription = if (passwordVisible) context.getString(R.string.hide_password) else context.getString(R.string.show_password),
                        tint = Color.White
                    )
                }
            }
        },
        modifier = Modifier.fillMaxWidth(),
        colors = TextFieldDefaults.colors(
            focusedTextColor = InputTextColor,
            unfocusedTextColor = InputTextColor,
            cursorColor = CursorColor,
            unfocusedLabelColor = LabelColor,
            focusedLabelColor = LabelColor,
            focusedIndicatorColor = if (isError) RedError else IndicatorColor,
            unfocusedIndicatorColor = IndicatorColor,
            focusedContainerColor = TextFieldContainerColor,
            unfocusedContainerColor = TextFieldContainerColor
        ),
        supportingText = {
            if (isError) {
                when {
                    value.length < 6 -> Text(context.getString(R.string.error_password_too_short), color = RedError)
                    !value.any { it.isDigit() } -> Text(context.getString(R.string.error_password_no_digit), color = RedError)
                    !value.any { it.isLetter() && it.code < 128 } -> Text(context.getString(R.string.error_password_no_latin), color = RedError)
                }
            }
        }
    )
}