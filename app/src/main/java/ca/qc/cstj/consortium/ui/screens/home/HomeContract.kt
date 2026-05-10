package ca.qc.cstj.consortium.ui.screens.home


sealed interface HomeAction {
    data class OnUpdateName(val name: String): HomeAction
    data class OpenDeliveriesScreen(val name: String): HomeAction
    data object OnRefreshProducts: HomeAction
    data class OnUploadProducts(val name: String): HomeAction
}

sealed interface HomeEvent {
    data object OnShowNameError: HomeEvent
    data object OnNavigateToDeliveriesScreen: HomeEvent
    data object OnStockRefreshed: HomeEvent
    data object OnDeliveriesUploaded: HomeEvent
}

