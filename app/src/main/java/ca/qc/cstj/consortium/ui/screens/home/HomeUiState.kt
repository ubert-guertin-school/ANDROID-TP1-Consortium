package ca.qc.cstj.consortium.ui.screens.home

import ca.qc.cstj.consortium.models.Trader

data class HomeUiState(
    val name: String = "",
    val trader: Trader = Trader(name),
    val isNameError: Boolean = false
)