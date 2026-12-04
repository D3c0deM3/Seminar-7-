package uz.ttpu.composearchlab.ui.taste

const val REQUIRED_LIKES = 3

data class Artist(val id: Int, val name: String, val genre: String)

val seedArtists = listOf(
    Artist(1, "Nilufar Skye", "Pop"),
    Artist(2, "Amir Neon", "Pop"),
    Artist(3, "Zarina Bloom", "Pop"),
    Artist(4, "Iron Caravan", "Rock"),
    Artist(5, "Qora Tun", "Rock"),
    Artist(6, "Steel Orchard", "Rock"),
    Artist(7, "Midnight Samarkand", "Jazz"),
    Artist(8, "Blue Registan", "Jazz"),
    Artist(9, "Saida Quartet", "Jazz"),
    Artist(10, "Silk Road Duo", "Folk"),
    Artist(11, "Navruz Ensemble", "Folk"),
    Artist(12, "Chor Minor", "Folk"),
)

/**
 * The whole Taste Picker screen as ONE immutable value: the single source of truth.
 * Only the three constructor parameters are stored; everything else is derived from them,
 * so the visible list, the counter and the Continue button can never get out of sync.
 *
 * Why read-only Set<Int> and copy(): the UI must never change state directly. It sends
 * events and the ViewModel produces a NEW state with copy(). An immutable value can't be
 * changed behind anyone's back, so it is safe to share between threads (no concurrency
 * problems) and Compose/StateFlow see every change as a new object ("Events in Compose").
 */
data class TastePickerState(
    val artists: List<Artist>,
    val selectedGenre: String? = null,      // null means "All"
    val likedIds: Set<Int> = emptySet(),
) {
    /** Distinct genres in order of appearance. */
    val genres: List<String>
        get() = artists.map { it.genre }.distinct()

    /** All artists, or only the selected genre. */
    val visibleArtists: List<Artist>
        get() = if (selectedGenre == null) artists else artists.filter { it.genre == selectedGenre }

    val likedCount: Int
        get() = likedIds.size

    val canContinue: Boolean
        get() = likedCount >= REQUIRED_LIKES
}
