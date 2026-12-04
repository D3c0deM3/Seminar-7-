package uz.ttpu.composearchlab.ui.signin

// A sealed interface fits better than an enum because the cases carry different data
// (Error has a message, SignedIn has an email), which enum constants cannot do;
// the compiler also checks that every case is handled in a `when`.
sealed interface SignInUiState {
    data object SignedOut : SignInUiState
    data object InProgress : SignInUiState
    data class Error(val message: String) : SignInUiState
    data class SignedIn(val email: String) : SignInUiState
}
