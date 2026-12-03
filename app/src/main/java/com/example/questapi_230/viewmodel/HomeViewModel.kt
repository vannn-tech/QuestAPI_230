package com.example.questapi_230.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.questapi_230.modeldata.DataSiswa
import com.example.questapi_230.repositori.RepositoryDataSiswa
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

import android.util.Log

sealed interface StatusUiSiswa {
    data class Success(val siswa: List<DataSiswa> = listOf()) :
        StatusUiSiswa
    object Error : StatusUiSiswa
    object Loading : StatusUiSiswa
}
class HomeViewModel(private val repositoryDataSiswa:
                    RepositoryDataSiswa): ViewModel() {
    var listSiswa: StatusUiSiswa by mutableStateOf(StatusUiSiswa
        .Loading)
        private set

    init{
        loadSiswa()
    }

    fun loadSiswa(){
        viewModelScope.launch {
            listSiswa = StatusUiSiswa.Loading
            listSiswa = try {
                StatusUiSiswa.Success(repositoryDataSiswa.getDataSiswa())
            } catch (e: IOException){
                Log.e("HomeViewModel", "IOException during loadSiswa", e)
                StatusUiSiswa.Error
            } catch (e: HttpException){
                Log.e("HomeViewModel", "HttpException during loadSiswa: code ${e.code()}", e)
                StatusUiSiswa.Error
            } catch (e: Exception) {
                Log.e("HomeViewModel", "Exception during loadSiswa: ${e.message}", e)
                StatusUiSiswa.Error
            }
        }
    }
}