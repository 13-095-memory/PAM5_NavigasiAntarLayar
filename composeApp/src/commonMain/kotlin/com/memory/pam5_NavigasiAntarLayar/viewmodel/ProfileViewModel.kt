package com.memory.pam5_NavigasiAntarLayar.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()
    fun toggleDarkMode() {
        _uiState.value = _uiState.value.copy(
            isDarkMode = !_uiState.value.isDarkMode
        )
    }
    fun startEditing() {
        _uiState.value = _uiState.value.copy(
            isEditing = true,
            editName = _uiState.value.name,
            editBio = _uiState.value.bio
        )
    }

    fun updateEditName(newName: String) {
        _uiState.value = _uiState.value.copy(editName = newName)
    }

    fun updateEditBio(newBio: String) {
        _uiState.value = _uiState.value.copy(editBio = newBio)
    }
    fun saveProfile() {
        _uiState.value = _uiState.value.copy(
            name = _uiState.value.editName,
            bio = _uiState.value.editBio,
            isEditing = false
        )
    }
    fun cancelEditing() {
        _uiState.value = _uiState.value.copy(isEditing = false)
    }
}