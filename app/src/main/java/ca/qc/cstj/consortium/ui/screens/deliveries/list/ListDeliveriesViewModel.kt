package ca.qc.cstj.consortium.ui.screens.deliveries.list

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import ca.qc.cstj.consortium.ConsortiumApplication
import ca.qc.cstj.consortium.data.repositories.DeliveryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update


class ListDeliveriesViewModel(application: Application): AndroidViewModel(application){
    private val _uiState = MutableStateFlow(ListDeliveriesUiState())
    val uiState = _uiState.asStateFlow()

    private val app = application.applicationContext as ConsortiumApplication
    private val deliveriesRepository = DeliveryRepository(app.database.deliveryDao())

    init {
        deliveriesRepository.retrieveAll().onEach { deliveries ->
            _uiState.update {
                it.copy(deliveries = deliveries)
            }
        }.launchIn(viewModelScope)
    }
}

