package uz.ttpu.composearchlab.ui.signin

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SignInViewModel : ViewModel() {

    // _uiState is private and mutable while uiState is a read-only State, so the state
    // can be changed in only one place: the ViewModel (state encapsulation).
    private val _uiState = mutableStateOf<SignInUiState>(SignInUiState.SignedOut)
    val uiState: State<SignInUiState>
        get() = _uiState

    fun onSignIn(email: String, password: String) {
        if (_uiState.value is SignInUiState.InProgress) return // double-tap protection

        _uiState.value = SignInUiState.InProgress
        viewModelScope.launch {
            delay(1500) // simulated network call
            // Hard-coded only because this is a simulation; a real app never does this.
            _uiState.value = if (password == "kotlin123") {
                SignInUiState.SignedIn(email)
            } else {
                SignInUiState.Error("Wrong email or password")
            }
        }
    }

    // Task 9: "the Snackbar was shown" is an event too. Consuming it resets the state,
    // so the recreated composition after a rotation has no Error left to show again.
    fun onErrorShown() {
        if (_uiState.value is SignInUiState.Error) {
            _uiState.value = SignInUiState.SignedOut
        }
    }
}
