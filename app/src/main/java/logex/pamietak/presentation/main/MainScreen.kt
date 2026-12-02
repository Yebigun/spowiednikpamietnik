package logex.pamietak.presentation.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun MainScreen(viewModel: MainViewModel)
{
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MainLayout(
        state = uiState,
        onClick = {}
    )
}