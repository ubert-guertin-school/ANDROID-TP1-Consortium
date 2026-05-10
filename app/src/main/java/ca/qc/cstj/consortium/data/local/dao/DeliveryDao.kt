package ca.qc.cstj.consortium.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import ca.qc.cstj.consortium.data.local.entities.DeliveryEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface DeliveryDao {
    @Insert
    suspend fun create(delivery: DeliveryEntity)

    @Query("SELECT * FROM deliveries")
    fun retrieveALl(): Flow<List<DeliveryEntity>>

    @Delete
    suspend fun deleteOne(delivery: DeliveryEntity)

    @Query("DELETE FROM deliveries")
    suspend fun deleteAll()

    @Update
    suspend fun update(note: DeliveryEntity)
}