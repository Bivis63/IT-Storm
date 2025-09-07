package com.example.lesson1.ui.theme.login

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lesson1.R
import com.example.lesson1.ui.theme.Background
import com.example.lesson1.ui.theme.ButtonColorDisabled
import com.example.lesson1.ui.theme.ButtonColorEnabled
import com.example.lesson1.ui.theme.ButtonTextColorDisabled
import com.example.lesson1.ui.theme.ButtonTextColorEnabled
import com.example.lesson1.ui.theme.TitleColor


@Composable
fun LoginScreen(
    viewModel: LoginViewModel = viewModel(),
    context: Context
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = context.getString(R.string.title),
                color = TitleColor,
                fontSize = 28.sp
            )
            Spacer(modifier = Modifier.width(8.dp))
            Image(
                modifier = Modifier.size(48.dp),
                painter = painterResource(R.drawable.ic_progress_bar),
                contentDescription = null
            )
        }

        Spacer(modifier = Modifier.height(178.dp))

        LoginTextField(
            value = viewModel.login,
            onValueChange = { viewModel.updateLogin(it) },
            label = context.getString(R.string.login),
            isError = viewModel.isLoginError,
            isLoginFailed = viewModel.loginFailed,
            errorMessage = context.getString(R.string.language_validation),
            context = context
        )

        PasswordTextField(
            value = viewModel.password,
            onValueChange = { viewModel.updatePassword(it) },
            isError = viewModel.isPasswordError,
            context = context
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(end = 12.dp),
            horizontalArrangement = Arrangement.End,
        ) {
            Button(
                onClick = {
                    if (viewModel.isButtonEnabled) {
                       viewModel.checkCredentials()
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (viewModel.isButtonEnabled) ButtonColorEnabled else ButtonColorDisabled,
                    contentColor = if (viewModel.isButtonEnabled) ButtonTextColorEnabled else ButtonTextColorDisabled
                ),
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier,
            ) {
                Text(
                    text = context.getString(R.string.textEnterButton),
                    fontSize = 14.sp
                )
            }
        }
    }
}
