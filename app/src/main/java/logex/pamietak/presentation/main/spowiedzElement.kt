package logex.pamietak.presentation.main

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import logex.pamietak.presentation.main.theme.PamietakTheme

@Composable
fun SpowiedzElement(
    modifier: Modifier,
    isChecked: Boolean,
    text: String?
) {
    Column(
        modifier = modifier
    ) {
        text?.let { Text(text = it)
        }
    }


}

@Preview(showBackground = true)
@Composable
fun spowiedzElementPreview() {
    PamietakTheme {
        SpowiedzElement(modifier = Modifier, true, "testowy pokazowy")
    }
}

