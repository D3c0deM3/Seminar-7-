package uz.ttpu.composearchlab.ui.signin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import uz.ttpu.composearchlab.ui.theme.ComposeArchLabTheme

/**
 * Task 7: stateless with respect to the SCREEN state. It renders whatever [uiState] says
 * and reports the "Sign in" tap through [onSignIn]. The typed text is UI-element state,
 * so it stays here, in rememberSaveable (it survives rotation, Task 9 scenario 4).
 */
@Composable
fun SignInScreen(
    uiState: SignInUiState,
    onSignIn: (email: String, password: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    Column(
        modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        when (uiState) {
            is SignInUiState.SignedIn -> {
                Text("Welcome, ${uiState.email}", style = MaterialTheme.typography.headlineSmall)
            }
            SignInUiState.InProgress -> {
                SignInForm(email, { email = it }, password, { password = it }, enabled = false, onSignIn = onSignIn)
                CircularProgressIndicator()
            }
            SignInUiState.SignedOut, is SignInUiState.Error -> {
                // The Error message itself is shown as a Snackbar by SignInRoute (Task 8).
                SignInForm(email, { email = it }, password, { password = it }, enabled = true, onSignIn = onSignIn)
            }
        }
    }
}

@Composable
private fun SignInForm(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    enabled: Boolean,
    onSignIn: (String, String) -> Unit,
) {
    OutlinedTextField(
        value = email,
        onValueChange = onEmailChange,
        label = { Text("Email") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        modifier = Modifier.fillMaxWidth(),
    )
    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        label = { Text("Password") },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        modifier = Modifier.fillMaxWidth(),
    )
    Button(
        onClick = { onSignIn(email, password) },
        enabled = enabled,                       // disabled while InProgress
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text("Sign in")
    }
}

/**
 * Tasks 7–9: the stateful route. It owns the ViewModel and the SnackbarHostState and
 * connects them to the stateless SignInScreen.
 */
@Composable
fun SignInRoute(viewModel: SignInViewModel = viewModel()) {
    val uiState = viewModel.uiState.value
    val snackbarHostState = remember { SnackbarHostState() }

    // Task 8 (the bug): without onErrorShown() the ViewModel still holds Error after a rotation,
    // and the recreated composition runs this effect again, so the same Snackbar re-appears.
    // Task 9 (the fix): report that the message was shown; the ViewModel resets to SignedOut.
    LaunchedEffect(uiState) {
        if (uiState is SignInUiState.Error) {
            snackbarHostState.showSnackbar(uiState.message)
            viewModel.onErrorShown()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        SignInScreen(uiState, viewModel::onSignIn, Modifier.padding(innerPadding))
    }
}

// ---- Four previews, one per state -------------------------------------------------

@Preview(showBackground = true, name = "SignedOut")
@Composable
private fun SignedOutPreview() = ComposeArchLabTheme {
    SignInScreen(SignInUiState.SignedOut, onSignIn = { _, _ -> })
}

@Preview(showBackground = true, name = "InProgress")
@Composable
private fun InProgressPreview() = ComposeArchLabTheme {
    SignInScreen(SignInUiState.InProgress, onSignIn = { _, _ -> })
}

@Preview(showBackground = true, name = "Error")
@Composable
private fun ErrorPreview() = ComposeArchLabTheme {
    SignInScreen(SignInUiState.Error("Wrong email or password"), onSignIn = { _, _ -> })
}

@Preview(showBackground = true, name = "SignedIn")
@Composable
private fun SignedInPreview() = ComposeArchLabTheme {
    SignInScreen(SignInUiState.SignedIn("amin@ttpu.uz"), onSignIn = { _, _ -> })
}
