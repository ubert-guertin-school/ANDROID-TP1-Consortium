package ca.qc.cstj.consortium.ui.navigation

sealed interface Route {
    data object HomeRoute: Route
    data class ListDeliveriesRoute(val username: String): Route
    data object AddDeliveryRoute: Route
}