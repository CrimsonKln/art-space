package com.example.artspace

import androidx.lifecycle.ViewModel
import com.example.artspace.data.MainRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainViewModel(
    private val mainRepository: MainRepository = MainRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(MainState())
    val uiState: StateFlow<MainState> = _uiState.asStateFlow()

    init {
        updateUIState()
    }

    private fun updateUIState() {
        val artwork = mainRepository.getCurrentArtwork()
        _uiState.update { currentState ->
            currentState.copy(
                imageID = artwork.imageID,
                title = artwork.title,
                authorAndYear = artwork.authorAndYear,
                hasNext = mainRepository.canMoveNext(),
                hasPrevious = mainRepository.canMovePrevious()
            )
        }
    }

    fun onClickNext() {
        mainRepository.moveToNext()
        updateUIState()
    }

    fun onClickPrevious() {
        mainRepository.moveToPrevious()
        updateUIState()
    }
}