package ca.qc.cstj.consortium.ui.screens.deliveries.add

import ca.qc.cstj.consortium.core.Constants

data class AddDeliveryUiState (
    val yefriumStock: Float = 0f,
    val ewhyxStock: Float = 0f,
    val gloyliumStock: Float = 0f,
    val blieriumStock: Float = 0f,
    val smiathilStock: Float = 0f,

    val yefriumToDeliver: Float = 0f,
    val ewhyxToDeliver: Float = 0f,
    val gloyliumToDeliver: Float = 0f,
    val blieriumToDeliver: Float = 0f,
    val smiathilToDeliver: Float = 0f
)