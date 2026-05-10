package ca.qc.cstj.consortium.data.repositories

import ca.qc.cstj.consortium.data.local.dao.DeliveryDao
import ca.qc.cstj.consortium.models.Delivery
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DeliveryRepository(private val deliveryDao: DeliveryDao) {
    suspend fun create(delivery: Delivery){
        deliveryDao.create(delivery.toEntity())
    }

    fun retrieveAll() : Flow<List<Delivery>> {
        return deliveryDao.retrieveALl().map { deliveries ->
            deliveries.map {
                it.toModel()
            }
        }
    }

    suspend fun deleteAll() {
        deliveryDao.deleteAll()
    }
}