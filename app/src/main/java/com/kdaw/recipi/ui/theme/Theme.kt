package com.kdaw.recipi.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Gives each colour a job. "onX" is the colour of text and icons drawn on top of X.
// Roles that are not listed, such as error, keep Material's dark defaults.
private val RecipiColors = darkColorScheme(
    primary = Yellow,
    onPrimary = OnYellow,
    primaryContainer = YellowDeep,
    onPrimaryContainer = YellowPale,

    secondary = Sand,
    onSecondary = OnSand,
    secondaryContainer = SandDeep,
    onSecondaryContainer = SandPale,

    tertiary = Herb,
    onTertiary = OnHerb,
    tertiaryContainer = HerbDeep,
    onTertiaryContainer = HerbPale,

    background = Black1,
    onBackground = TextMain,
    surface = Black1,
    onSurface = TextMain,
    surfaceVariant = Black5,
    onSurfaceVariant = TextQuiet,

    surfaceDim = Black1,
    surfaceBright = Black6,
    surfaceContainerLowest = Black0,
    surfaceContainerLow = Black2,
    surfaceContainer = Black3,
    surfaceContainerHigh = Black4,
    surfaceContainerHighest = Black5,
    surfaceTint = Yellow,

    outline = Line,
    outlineVariant = LineQuiet,

    inverseSurface = TextMain,
    inverseOnSurface = Black4,
    inversePrimary = YellowDeep,
)

/** Always dark, whatever the phone's light/dark setting is. */
@Composable
fun RecipiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RecipiColors,
        typography = Typography,
        content = content
    )
}

@Preview
@Composable
private fun RecipiThemePreview() {
    RecipiTheme {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("My recipes", style = MaterialTheme.typography.headlineSmall)
                Card {
                    Column(Modifier.padding(16.dp)) {
                        Text("Tomato soup", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Half the salt",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Button(onClick = {}) { Text("Save version") }
                OutlinedButton(onClick = {}) { Text("Cancel") }
            }
        }
    }
}
