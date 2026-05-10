package ca.qc.cstj.consortium.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import ca.qc.cstj.consortium.core.Constants
import ca.qc.cstj.consortium.core.now
import ca.qc.cstj.consortium.models.Delivery
import kotlinx.datetime.LocalDateTime

@Entity(tableName = "deliveries")
data class DeliveryEntity(
    @PrimaryKey(autoGenerate = true) val idDelivery: Int = 0,

    val tefrium: Float = 0f,
    val ewhyx: Float = 0f,
    val gloylium: Float = 0f,
    val blierium: Float = 0f,
    val smiathil: Float = 0f,

    val deliveryDate: LocalDateTime = LocalDateTime.now()
){
    fun toModel(): Delivery {
        return Delivery(
            idDelivery = idDelivery,
            yefrium = tefrium,
            ewhyx = ewhyx,
            gloylium = gloylium,
            blierium = blierium,
            smiathil = smiathil,
            deliveryDate = deliveryDate
        )
    }
}