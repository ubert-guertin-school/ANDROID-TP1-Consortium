package ca.qc.cstj.consortium.ui.screens.deliveries.list

import ca.qc.cstj.consortium.models.Delivery

data class ListDeliveriesUiState(
    val deliveries: List<Delivery> = listOf()
) { }