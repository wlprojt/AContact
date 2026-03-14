package com.example.myphone


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class ContactUiState(
    val contacts: List<Contact> = emptyList()
)

class ContactViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ContactRepository(application)

    private val _uiState = MutableStateFlow(ContactUiState())
    val uiState: StateFlow<ContactUiState> = _uiState

    fun loadContacts() {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.getContacts()
            _uiState.value = ContactUiState(contacts = result)
        }
    }
}