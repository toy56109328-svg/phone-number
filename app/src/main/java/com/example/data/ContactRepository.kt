package com.example.data

import kotlinx.coroutines.flow.Flow

class ContactRepository(private val contactDao: ContactDao) {

    val allContacts: Flow<List<ContactEntity>> = contactDao.getAllContacts()

    suspend fun insertContact(contact: ContactEntity) {
        contactDao.insertContact(contact)
    }

    suspend fun updateContact(contact: ContactEntity) {
        contactDao.updateContact(contact)
    }

    suspend fun deleteContact(contact: ContactEntity) {
        contactDao.deleteContact(contact)
    }

    suspend fun toggleFavorite(contactId: Long, currentStatus: Boolean) {
        contactDao.updateFavorite(contactId, !currentStatus)
    }

    suspend fun ensureInitialDataIfEmpty() {
        if (contactDao.getContactCount() == 0) {
            contactDao.insertAllContacts(InitialData.getSeedContacts())
        }
    }
}
