package ca.qc.cstj.consortium.ui.screens.deliveries.add

import ca.qc.cstj.consortium.models.Delivery

sealed interface AddDeliveryAction {
    data class UpdateYefirum(val quantity: Float) : AddDeliveryAction
    data class UpdateEwhyx(val quantity: Float) : AddDeliveryAction
    data class UpdateGloylium(val quantity: Float) : AddDeliveryAction
    data class UpdateBlierium(val quantity: Float) : AddDeliveryAction
    data class UpdateSmiathil(val quantity: Float) : AddDeliveryAction

    data object Save : AddDeliveryAction
}

sealed interface AddDeliveryEvent {
    data object OnDeliverySaved: AddDeliveryEvent
    data object OnDeliveryError: AddDeliveryEvent
}