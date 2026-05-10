package ca.qc.cstj.consortium.ui.screens.home

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import ca.qc.cstj.consortium.ConsortiumApplication
import ca.qc.cstj.consortium.data.repositories.DeliveryRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(application: Application): AndroidViewModel(application){
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    private val _events = Channel<HomeEvent>(capacity = Channel.BUFFERED)
    val uiEvents = _events.receiveAsFlow()

    private val app = application.applicationContext as ConsortiumApplication
    private val userPreferencesRepository = app.userPreferencesRepository
    private val deliveriesRepository = DeliveryRepository(app.database.deliveryDao())

    init {
        userPreferencesRepository.traderFlow.onEach { trader ->
            _uiState.update { it.copy(name = trader.name, trader = trader) }
        }.launchIn(viewModelScope)
    }

    fun onAction(action: HomeAction) {
        when(action) {
            is HomeAction.OnUpdateName -> onUpdateName(action.name)
            is HomeAction.OpenDeliveriesScreen -> openDeliveriesScreen(action.name)
            is HomeAction.OnRefreshProducts -> onRefreshProducts()
            is HomeAction.OnUploadProducts -> onUploadProducts(action.name)
        }
    }

    private fun onUpdateName(name: String) {
        _uiState.update { it.copy(name = name) }
    }

    private fun sendEventToUi(event: HomeEvent) {
        viewModelScope.launch {
            _events.send(event)
        }
    }

    private fun openDeliveriesScreen(name: String) {
        val isNameError = name.isBlank()
        _uiState.update { it.copy(isNameError = isNameError) }

        if (isNameError) {
            sendEventToUi(HomeEvent.OnShowNameError)
        } else {
            viewModelScope.launch {
                userPreferencesRepository.updateName(name)
                sendEventToUi(HomeEvent.OnNavigateToDeliveriesScreen)
            }
        }
    }

    private fun onRefreshProducts() {
        if (_uiState.value.name.isBlank()) {
            sendEventToUi(HomeEvent.OnShowNameError)
            return
        }

        viewModelScope.launch {
            userPreferencesRepository.updateName(_uiState.value.name)
            userPreferencesRepository.addRandomStock()
            sendEventToUi(HomeEvent.OnStockRefreshed)
        }
    }

    private fun onUploadProducts(name: String) {
        if (name.isBlank()) {
            sendEventToUi(HomeEvent.OnShowNameError)
            return
        }

        viewModelScope.launch {
            deliveriesRepository.deleteAll()
            sendEventToUi(HomeEvent.OnDeliveriesUploaded)
        }
    }

}