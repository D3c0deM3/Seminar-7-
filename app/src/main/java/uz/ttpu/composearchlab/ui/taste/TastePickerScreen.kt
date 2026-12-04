package uz.ttpu.composearchlab.ui.taste

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import uz.ttpu.composearchlab.ui.theme.ComposeArchLabTheme

/** Stateless screen: state comes down, the two events go up. */
@Composable
fun TastePickerScreen(
    state: TastePickerState,
    onGenreClick: (String) -> Unit,
    onLikeClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            TastePickerBottomBar(
                likedCount = state.likedCount,
                required = REQUIRED_LIKES,
                canContinue = state.canContinue,
                onContinueClick = { Log.d("TastePicker", "Continue with ${state.likedIds}") },
                onSkipClick = { Log.d("TastePicker", "Later") },
            )
        },
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            Text(
                "Choose artists you like",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp),
            )
            GenreChips(state.genres, state.selectedGenre, onGenreClick)
            ArtistGrid(state.visibleArtists, state.likedIds, onLikeClick)
        }
    }
}

/** Stateful route: collects the StateFlow only while the screen is at least STARTED. */
@Composable
fun TastePickerRoute(viewModel: TastePickerViewModel = viewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    TastePickerScreen(
        state = state,
        onGenreClick = viewModel::onGenreClick,
        onLikeClick = viewModel::onArtistLikeToggled,
    )
}

@Preview(showBackground = true)
@Composable
private fun TastePickerScreenPreview() = ComposeArchLabTheme {
    TastePickerScreen(
        state = TastePickerState(seedArtists, selectedGenre = "Pop", likedIds = setOf(1, 2)),
        onGenreClick = {},
        onLikeClick = {},
    )
}
