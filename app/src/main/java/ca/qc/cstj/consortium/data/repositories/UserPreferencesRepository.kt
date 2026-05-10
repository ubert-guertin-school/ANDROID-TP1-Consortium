package ca.qc.cstj.consortium.data.repositories

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import ca.qc.cstj.consortium.core.Constants
import ca.qc.cstj.consortium.models.Trader
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserPreferencesRepository(private val dataStore: DataStore<Preferences>) {

    private companion object {
        val MERCHANT_NAME = stringPreferencesKey("merchant_name")
        val STOCK_YEFRIUM = floatPreferencesKey("stock_yefrium")
        val STOCK_EWHYX = floatPreferencesKey("stock_ewhyx")
        val STOCK_GLOYLIUM = floatPreferencesKey("stock_gloylium")
        val STOCK_BLIERIUM = floatPreferencesKey("stock_blierium")
        val STOCK_SMIATHIL = floatPreferencesKey("stock_smiathil")
    }

    val traderFlow: Flow<Trader> = dataStore.data.map { preferences ->
        Trader(
            name = preferences[MERCHANT_NAME] ?: "",
            yefrium = preferences[STOCK_YEFRIUM] ?: 0f,
            ewhyx = preferences[STOCK_EWHYX] ?: 0f,
            gloylium = preferences[STOCK_GLOYLIUM] ?: 0f,
            blierium = preferences[STOCK_BLIERIUM] ?: 0f,
            smiathil = preferences[STOCK_SMIATHIL] ?: 0f
        )
    }

    suspend fun updateName(name: String) {
        dataStore.edit { preferences ->
            preferences[MERCHANT_NAME] = name
        }
    }

    suspend fun addRandomStock() {
        dataStore.edit { preferences ->
            preferences[STOCK_YEFRIUM] = (preferences[STOCK_YEFRIUM] ?: 0f) + Constants.REFRESH_RANGE.random()
            preferences[STOCK_EWHYX] = (preferences[STOCK_EWHYX] ?: 0f) + Constants.REFRESH_RANGE.random()
            preferences[STOCK_GLOYLIUM] = (preferences[STOCK_GLOYLIUM] ?: 0f) + Constants.REFRESH_RANGE.random()
            preferences[STOCK_BLIERIUM] = (preferences[STOCK_BLIERIUM] ?: 0f) + Constants.REFRESH_RANGE.random()
            preferences[STOCK_SMIATHIL] = (preferences[STOCK_SMIATHIL] ?: 0f) + Constants.REFRESH_RANGE.random()
        }
    }

    suspend fun subtractStock(yefrium: Float, ewhyx: Float, gloylium: Float, blierium: Float, smiathil: Float) {
        dataStore.edit { preferences ->
            val newYefrium = (preferences[STOCK_YEFRIUM] ?: 0f) - yefrium
            preferences[STOCK_YEFRIUM] = if (newYefrium < 0f) 0f else newYefrium

            val newEwhyx = (preferences[STOCK_EWHYX] ?: 0f) - ewhyx
            preferences[STOCK_EWHYX] = if (newEwhyx < 0f) 0f else newEwhyx

            val newGloylium = (preferences[STOCK_GLOYLIUM] ?: 0f) - gloylium
            preferences[STOCK_GLOYLIUM] = if (newGloylium < 0f) 0f else newGloylium

            val newBlierium = (preferences[STOCK_BLIERIUM] ?: 0f) - blierium
            preferences[STOCK_BLIERIUM] = if (newBlierium < 0f) 0f else newBlierium

            val newSmiathil = (preferences[STOCK_SMIATHIL] ?: 0f) - smiathil
            preferences[STOCK_SMIATHIL] = if (newSmiathil < 0f) 0f else newSmiathil
        }
    }
}