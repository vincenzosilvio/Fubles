package com.example.fublesapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fublesapp.R // Import per R (risorse)
import com.example.fublesapp.ui.theme.FublesAppTheme // Import per il tuo tema

@Composable
fun AuthScreen(
    onLoginClicked: () -> Unit, // Lambda functions to handle login
    onRegisterClicked: () -> Unit, //Lambda functions to handle register
    modifier: Modifier = Modifier
) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center, //Center its contents vertically
            horizontalAlignment = Alignment.CenterHorizontally //Center its contents horizontally
        ) {
            Text(
                text = stringResource(id = R.string.welcome_to_app, stringResource(id = R.string.app_name)),
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp)) //create empty vertical space between the text and the buttons
            Text(
                text = stringResource(id = R.string.discover_and_play),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = onLoginClicked,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
            ) {
                Text(text = stringResource(id = R.string.login))
            }
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedButton(
                onClick = onRegisterClicked,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
            ) {
                Text(text = stringResource(id = R.string.register))
            }
        }
    }
}

//allows developers to see a live preview of the AuthScreen's appearance directly within Android Studio
@Preview(showBackground = true, device = "spec:width=360dp,height=640dp,dpi=480")
@Composable
fun AuthScreenPreview() {
    FublesAppTheme {
        AuthScreen(onLoginClicked = {}, onRegisterClicked = {})
    }
}