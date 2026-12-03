package com.example.questapi_0097.uicontroller.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.questapi_0097.R
import com.example.questapi_0097.uicontroller.route.DestinasiEdit
import com.example.questapi_0097.uicontroller.viewmodel.EditViewModel
import com.example.questapi_0097.uicontroller.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditSiswaScreen(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    var updateFailed by rememberSaveable { mutableStateOf(false) }
    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(DestinasiEdit.titleRes),
                canNavigateBack = true,
                navigateUp = onNavigateUp
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            when {
                viewModel.isLoading -> LoadingScreen(modifier = Modifier.fillMaxSize())
                viewModel.loadFailed -> ErrorScreen(
                    retryAction = viewModel::loadSiswa,
                    modifier = Modifier.fillMaxSize()
                )
                else -> {
                    EntrySiswaBody(
                        uiStateSiswa = viewModel.uiStateSiswa,
                        onSiswaValueChange = viewModel::updateUiState,
                        onSaveClick = {
                            coroutineScope.launch {
                                if (viewModel.editSatuSiswa()) {
                                    navigateBack()
                                } else {
                                    updateFailed = true
                                }
                            }
                        }
                    )
                    if (updateFailed) {
                        Text(
                            text = stringResource(R.string.gagal),
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}
