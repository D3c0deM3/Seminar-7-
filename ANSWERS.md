# Seminar 7 — Lab 8: Architecting a Compose UI (ComposeArchLab)

This is a copy of your `~/Desktop/ComposeArchLab` project (Tasks 1–6 were already done there) with
**Tasks 7–15 added**. Open the `Seminar 7` folder in Android Studio. `CURRENT_SCREEN` at the top of
`MainActivity.kt` picks the screen: `Name` (Tasks 2–3), `News` (4), `SignIn` (7–9) or `TastePicker` (13–14, the default).

**Git (Task 1):** this copy has no `.git`. Your real repository is still `~/Desktop/ComposeArchLab`, on
branch `lab-8`. To keep the history there, copy the new files below into it and commit.

| Task | File |
|---|---|
| 2–3 | `MainActivity.kt` (`NameScreen`, `NameField`, preview) |
| 4 | `NewsScreen.kt` |
| 5 | `ui/signin/SignInUiState.kt` |
| 6, 9 | `ui/signin/SignInViewModel.kt` (`onSignIn`, **`onErrorShown`**) |
| 7–9 | **`ui/signin/SignInScreen.kt`** (`SignInScreen`, `SignInRoute`, 4 previews) |
| 10 | **`ui/taste/TastePickerState.kt`** |
| 11 | **`ui/taste/TastePickerViewModel.kt`** |
| 12 | **`ui/taste/ArtistCard.kt`**, **`ArtistGrid.kt`** (+ previews) |
| 13 | **`ui/taste/GenreChips.kt`**, **`TastePickerScreen.kt`** (`TastePickerScreen`, `TastePickerRoute`) |
| 14 | **`ui/taste/TastePickerBottomBar.kt`** (+ 0/2/3 previews) |
| 15 | **`app/src/test/.../TastePickerViewModelTest.kt`** (4 tests) |

New dependency: `material-icons-core` (for `Icons.Default.Favorite` / `FavoriteBorder`).

## Comments the lab asks for (also written in the code)
- **Task 2**: `rememberSaveable` writes the value into the saved-state Bundle, which survives the activity
  being recreated on rotation. Plain `remember` is lost along with the old composition.
- **Task 4**: `Header(title, subtitle)` is better. It gets only what it draws, so it is skipped when only
  `views` changes (expected log: `Header(news)` ×6, `Header(title, subtitle)` ×1). Group parameters into a
  class when they always travel together and the list gets long.
- **Task 5**: a sealed interface, because the cases carry **different data** (`message`, `email`), which enum
  constants can't. `when` is also checked for exhaustiveness.
- **Task 6**: `_uiState` is private and mutable, `uiState` is a read-only `State`, so the state can be
  changed in **only one place, the ViewModel** (state encapsulation).
- **Task 8 (the bug)**: after rotation the same Snackbar appears again. The **ViewModel survived** the
  rotation and still holds `Error`, and the **recreated composition** runs `LaunchedEffect(uiState)` again.
- **Task 9 (the fix)**: after `showSnackbar(...)` returns, the route calls `viewModel.onErrorShown()`, which
  resets `Error` to `SignedOut`, so the message is shown exactly once.
- **Task 10**: the UI must never change state directly. It sends events, and the ViewModel creates a new
  value with `copy`. Immutable values can't change behind anyone's back, so there are no concurrency problems.

## Expected checkpoint results (verify on your device)
- **Task 7**: `kotlin123` → spinner for ~1.5 s → "Welcome, …". Any other password → the form comes back.
- **Task 9**: wrong password → Snackbar once, nothing after rotation. Correct password → "Welcome" survives rotation.
  A fast double tap → one request (`onSignIn` returns early while `InProgress`, and the button is disabled).
  A typed email survives rotation (`rememberSaveable`).
- **Task 13**: "Rock" → 3 artists, "Rock" again → 12. Likes stay filled across filters (they live in the state).
- **Task 14**: the ring fills, and Continue is enabled at 3 likes. Likes survive rotation (the ViewModel survives).
  In the Layout Inspector, liking one more artist should recompose the **bottom bar** (count and ring) and
  **that one ArtistCard**. The other cards are skipped (same `artist`/`liked`, stable lambdas, `key = id`).
- **Task 15**: 4 green tests. With `>` instead of `>=`, `continue_is_enabled_only_after_three_likes` fails. Revert it.
