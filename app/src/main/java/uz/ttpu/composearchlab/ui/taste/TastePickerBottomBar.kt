package uz.ttpu.composearchlab.ui.taste

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import uz.ttpu.composearchlab.ui.theme.ComposeArchLabTheme

/** A pure function of likedCount and canContinue. */
@Composable
fun TastePickerBottomBar(
    likedCount: Int,
    required: Int,
    canContinue: Boolean,
    onContinueClick: () -> Unit,
    onSkipClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp),
        shape = RoundedCornerShape(24.dp),
        tonalElevation = 3.dp,
        shadowElevation = 3.dp,
    ) {
        Row(
            Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(44.dp)) {
                CircularProgressIndicator(
                    progress = { (likedCount.toFloat() / required).coerceAtMost(1f) },
                    modifier = Modifier.size(44.dp),
                )
                Text("$likedCount", style = MaterialTheme.typography.labelLarge)
            }
            Text(
                "Pick $required artists you like",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f),
            )
            TextButton(onClick = onSkipClick) { Text("Later") }
            Button(onClick = onContinueClick, enabled = canContinue) { Text("Continue") }
        }
    }
}

@Composable
private fun BarPreview(liked: Int) = ComposeArchLabTheme {
    TastePickerBottomBar(liked, REQUIRED_LIKES, liked >= REQUIRED_LIKES, {}, {})
}

@Preview(showBackground = true, name = "0 liked")
@Composable
private fun Bar0Preview() = BarPreview(0)

@Preview(showBackground = true, name = "2 liked")
@Composable
private fun Bar2Preview() = BarPreview(2)

@Preview(showBackground = true, name = "3 liked")
@Composable
private fun Bar3Preview() = BarPreview(3)
