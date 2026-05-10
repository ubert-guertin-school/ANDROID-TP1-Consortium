package ca.qc.cstj.consortium

import android.app.Application
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import ca.qc.cstj.consortium.data.AppDatabase
import ca.qc.cstj.consortium.data.repositories.UserPreferencesRepository

class ConsortiumApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val dataStore: DataStore<Preferences> by preferencesDataStore("consortium_datastore")
    val userPreferencesRepository by lazy { UserPreferencesRepository(dataStore) }
}