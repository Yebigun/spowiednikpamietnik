package logex.pamietak.presentation.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import logex.pamietak.presentation.main.theme.PamietakTheme

@Composable
fun MainLayout(
    state: HomeUiState,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        LazyColumn(

        ) {

        }

        Button(
            onClick= onClick
        ){
            Text("Tekst")
        }
    }

}

@Preview(showBackground = true)
@Composable
fun previewMainLayout(){
    PamietakTheme() {
        MainLayout(
            state = HomeUiState(),
            onClick = {}
        )
    }
}