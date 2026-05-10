package ca.qc.cstj.consortium.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

import ca.qc.cstj.consortium.data.local.Converters
import ca.qc.cstj.consortium.data.local.dao.DeliveryDao
import ca.qc.cstj.consortium.data.local.entities.DeliveryEntity

//
@Database(entities = [DeliveryEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase: RoomDatabase() {
    abstract fun deliveryDao() : DeliveryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "consortium_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}