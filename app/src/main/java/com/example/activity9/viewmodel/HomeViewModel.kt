package com.example.activity9.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.activity9.modeldata.DataSiswa
import com.example.activity9.repositori.RepositoryDataSiswa
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface StatusUiSiswa {
    data class Success(val siswa: List<DataSiswa> = listOf()) : StatusUiSiswa
    object Error : StatusUiSiswa
    object Loading : StatusUiSiswa
}

class HomeViewModel(private val repositoryDataSiswa: RepositoryDataSiswa) : ViewModel() {
    var listSiswa: StatusUiSiswa by mutableStateOf(StatusUiSiswa.Loading)
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {
            listSiswa = StatusUiSiswa.Loading
            listSiswa = try {
                StatusUiSiswa.Success(repositoryDataSiswa.getDataSiswa())
            } catch (e: IOException) {
                println("ERROR LOAD SISWA (IO): ${e.stackTraceToString()}")
                StatusUiSiswa.Error
            } catch (e: HttpException) {
                println("ERROR LOAD SISWA (HTTP ${e.code()}): ${e.message()}")
                StatusUiSiswa.Error
            } catch (e: Exception) {
                println("ERROR LOAD SISWA: ${e.stackTraceToString()}")
                StatusUiSiswa.Error
            }
        }
    }
}