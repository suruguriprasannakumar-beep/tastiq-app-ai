package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.customerDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "tastiq_customer_prefs"
)

data class SavedCustomerDetails(
    val name: String = "",
    val phone: String = "",
    val address: String = ""
)

class CustomerPreferences(private val context: Context) {

    private object Keys {
        val NAME = stringPreferencesKey("customer_name")
        val PHONE = stringPreferencesKey("customer_phone")
        val ADDRESS = stringPreferencesKey("customer_address")
    }

    val customerDetailsFlow: Flow<SavedCustomerDetails> = context.customerDataStore.data.map { prefs ->
        SavedCustomerDetails(
            name = prefs[Keys.NAME].orEmpty(),
            phone = prefs[Keys.PHONE].orEmpty(),
            address = prefs[Keys.ADDRESS].orEmpty()
        )
    }

    suspend fun saveDetails(name: String? = null, phone: String? = null, address: String? = null) {
        context.customerDataStore.edit { prefs ->
            name?.let { prefs[Keys.NAME] = it }
            phone?.let { prefs[Keys.PHONE] = it }
            address?.let { prefs[Keys.ADDRESS] = it }
        }
    }
}
