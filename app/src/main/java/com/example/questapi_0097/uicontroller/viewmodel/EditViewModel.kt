package com.example.questapi_0097.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.questapi_0097.modeldata.DetailSiswa
import com.example.questapi_0097.modeldata.UIStateSiswa
import com.example.questapi_0097.modeldata.toDataSiswa
import com.example.questapi_0097.modeldata.toUiStateSiswa
import com.example.questapi_0097.repositori.RepositoryDataSiswa
import com.example.questapi_0097.uicontroller.route.DestinasiEdit
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {
    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set
    var isLoading by mutableStateOf(true)
        private set
    var loadFailed by mutableStateOf(false)
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {
            isLoading = true
            loadFailed = false
            try {
                uiStateSiswa = repositoryDataSiswa.getSatuSiswa(idSiswa).toUiStateSiswa(true)
            } catch (e: IOException) {
                loadFailed = true
            } catch (e: HttpException) {
                loadFailed = true
            } finally {
                isLoading = false
            }
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    fun validasiInput(uiState: DetailSiswa = uiStateSiswa.detailSiswa): Boolean =
        with(uiState) {
            nama.isNotBlank() && alamat.isNotBlank() && telpon.isNotBlank()
        }

    suspend fun editSatuSiswa(): Boolean {
        if (!validasiInput()) return false

        return try {
            repositoryDataSiswa.editSatuSiswa(
                idSiswa,
                uiStateSiswa.detailSiswa.toDataSiswa()
            ).isSuccessful
        } catch (e: IOException) {
            false
        } catch (e: HttpException) {
            false
        }
    }
}
