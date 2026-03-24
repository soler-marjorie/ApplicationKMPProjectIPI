package com.example.applicationkmpprojectipi.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.applicationkmpprojectipi.data.remote.PhotographerAPI
import com.example.applicationkmpprojectipi.data.remote.PhotographerDTO
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    val dataList = MutableStateFlow(emptyList<PhotographerDTO>())
    val runInProgress = MutableStateFlow(false)
    val errorMessage = MutableStateFlow("")

    init {//Création d'un jeu de donnée au démarrage
        loadFakeData()
        // loadPhotographers()
    }

    fun loadFakeData(runInProgress :Boolean = false, errorMessage:String = "" ) {
        this.runInProgress.value = runInProgress
        this.errorMessage.value = errorMessage
        dataList.value = listOf(
            PhotographerDTO(
                id = 1,
                stageName = "Luna Shot",
                photoUrl = "https://picsum.photos/200",
                story = "Photographe spécialisée dans les portraits urbains.",
                portfolio = listOf(
                    "https://picsum.photos/300/200",
                    "https://picsum.photos/301/200"
                )
            ),
            PhotographerDTO(
                id = 2,
                stageName = "Golden Lens",
                photoUrl = "https://picsum.photos/201",
                story = "Passionné de paysages et de lumière naturelle.",
                portfolio = listOf(
                    "https://picsum.photos/302/200",
                    "https://picsum.photos/303/200"
                )
            ),
            PhotographerDTO(
                id = 3,
                stageName = "Noir Frame",
                photoUrl = "https://picsum.photos/202",
                story = "Univers artistique en noir et blanc.",
                portfolio = listOf(
                    "https://picsum.photos/304/200",
                    "https://picsum.photos/305/200"
                )
            ),
            PhotographerDTO(
                id = 4,
                stageName = "Pixel Dream",
                photoUrl = "https://picsum.photos/203",
                story = "Créatrice d’images colorées et narratives.",
                portfolio = listOf(
                    "https://picsum.photos/306/200",
                    "https://picsum.photos/307/200"
                )
            )
        ).shuffled() //shuffled() pour avoir un ordre différent à chaque appel
    }

    fun loadPhotographers() {
        runInProgress.value = true
        viewModelScope.launch(Dispatchers.IO) {
            try {
                dataList.value = PhotographerAPI.loadPhotographers()
            } catch (e: Exception) {
                e.printStackTrace()
                errorMessage.value = e.message ?: "Une erreur est survenue"
            }
            runInProgress.value = false
        }
    }
}
