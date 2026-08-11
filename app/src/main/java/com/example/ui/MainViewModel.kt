package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.ContactEntity
import com.example.data.ContactRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ContactRepository

    val searchQuery = MutableStateFlow("")
    val selectedDepartment = MutableStateFlow("전체")
    val onlyFavorites = MutableStateFlow(false)
    val isTableView = MutableStateFlow(true) // Default to official table format

    val selectedContactForDetail = MutableStateFlow<ContactEntity?>(null)
    val editingContact = MutableStateFlow<ContactEntity?>(null)
    val isAddEditOpen = MutableStateFlow(false)

    init {
        val dao = AppDatabase.getDatabase(application).contactDao()
        repository = ContactRepository(dao)
        viewModelScope.launch {
            repository.ensureInitialDataIfEmpty()
        }
    }

    val filteredContacts: StateFlow<List<ContactEntity>> = combine(
        repository.allContacts,
        searchQuery,
        selectedDepartment,
        onlyFavorites
    ) { contacts, query, dept, favOnly ->
        val trimmedQuery = query.trim().lowercase()

        contacts.filter { contact ->
            // Department filter
            val matchesDept = if (dept == "전체") {
                true
            } else if (dept == "도시/교통") {
                contact.department.contains("도시") || contact.department.contains("교통") || contact.department.contains("건설")
            } else if (dept == "재난/당직") {
                contact.department.contains("재난") || contact.department.contains("당직") || contact.isEmergency
            } else {
                contact.department.contains(dept)
            }

            // Favorites filter
            val matchesFav = if (favOnly) contact.isFavorite else true

            // Keyword search query filter
            val matchesQuery = if (trimmedQuery.isEmpty()) {
                true
            } else {
                contact.name.lowercase().contains(trimmedQuery) ||
                contact.position.lowercase().contains(trimmedQuery) ||
                contact.department.lowercase().contains(trimmedQuery) ||
                contact.phoneNumber.contains(trimmedQuery) ||
                contact.extension.contains(trimmedQuery) ||
                contact.mainTasks.lowercase().contains(trimmedQuery) ||
                contact.keywords.lowercase().contains(trimmedQuery) ||
                contact.officeLocation.lowercase().contains(trimmedQuery)
            }

            matchesDept && matchesFav && matchesQuery
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun onSearchQueryChange(newQuery: String) {
        searchQuery.value = newQuery
    }

    fun onSelectPresetKeyword(keyword: String) {
        if (searchQuery.value == keyword) {
            searchQuery.value = "" // Toggle off
        } else {
            searchQuery.value = keyword
        }
    }

    fun onDepartmentSelect(dept: String) {
        selectedDepartment.value = dept
    }

    fun toggleFavoritesFilter() {
        onlyFavorites.value = !onlyFavorites.value
    }

    fun toggleViewMode() {
        isTableView.value = !isTableView.value
    }

    fun toggleFavoriteContact(contact: ContactEntity) {
        viewModelScope.launch {
            repository.toggleFavorite(contact.id, contact.isFavorite)
        }
    }

    fun showDetailDialog(contact: ContactEntity) {
        selectedContactForDetail.value = contact
    }

    fun dismissDetailDialog() {
        selectedContactForDetail.value = null
    }

    fun openAddContactDialog() {
        editingContact.value = null
        isAddEditOpen.value = true
    }

    fun openEditContactDialog(contact: ContactEntity) {
        editingContact.value = contact
        isAddEditOpen.value = true
    }

    fun dismissAddEditDialog() {
        isAddEditOpen.value = false
        editingContact.value = null
    }

    fun saveContact(contact: ContactEntity) {
        viewModelScope.launch {
            if (contact.id == 0L) {
                repository.insertContact(contact)
            } else {
                repository.updateContact(contact)
            }
            dismissAddEditDialog()
        }
    }

    fun deleteContact(contact: ContactEntity) {
        viewModelScope.launch {
            repository.deleteContact(contact)
            if (selectedContactForDetail.value?.id == contact.id) {
                dismissDetailDialog()
            }
        }
    }
}
