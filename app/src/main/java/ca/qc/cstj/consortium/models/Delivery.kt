package ca.qc.cstj.consortium.models

import kotlinx.datetime.LocalDateTime
import ca.qc.cstj.consortium.core.now
import ca.qc.cstj.consortium.data.local.entities.DeliveryEntity

data class Delivery(
    val idDelivery: Int,

    val yefrium: Float = 0f,
    val ewhyx: Float = 0f,
    val gloylium: Float = 0f,
    val blierium: Float = 0f,
    val smiathil: Float = 0f,

    val deliveryDate: LocalDateTime = LocalDateTime.now(),
) {
    fun toEntity() : DeliveryEntity {
        return DeliveryEntity(
            idDelivery = idDelivery,
            tefrium = yefrium,
            ewhyx = ewhyx,
            gloylium = gloylium,
            blierium = blierium,
            smiathil = smiathil,
            deliveryDate = deliveryDate
        )
    }
}