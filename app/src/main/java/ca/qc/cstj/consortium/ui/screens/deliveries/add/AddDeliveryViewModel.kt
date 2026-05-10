package ca.qc.cstj.consortium.ui.screens.deliveries.add

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import ca.qc.cstj.consortium.ConsortiumApplication
import ca.qc.cstj.consortium.data.repositories.DeliveryRepository
import ca.qc.cstj.consortium.models.Delivery
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class AddDeliveryViewModel(application: Application): AndroidViewModel(application){
    private val _uiState = MutableStateFlow(AddDeliveryUiState())
    val uiState = _uiState.asStateFlow()

    private val _events = Channel<AddDeliveryEvent>(capacity = Channel.BUFFERED)
    val uiEvents = _events.receiveAsFlow()

    private val app = application.applicationContext as ConsortiumApplication
    private val deliveriesRepository = DeliveryRepository(app.database.deliveryDao())
    private val userPreferencesRepository = app.userPreferencesRepository

    init {
        userPreferencesRepository.traderFlow.onEach { trader ->
            _uiState.update { state ->
                state.copy(
                    yefriumStock = trader.yefrium,
                    ewhyxStock = trader.ewhyx,
                    gloyliumStock = trader.gloylium,
                    blieriumStock = trader.blierium,
                    smiathilStock = trader.smiathil,

                    yefriumToDeliver = if (state.yefriumToDeliver > trader.yefrium) trader.yefrium else state.yefriumToDeliver,
                    ewhyxToDeliver = if (state.ewhyxToDeliver > trader.ewhyx) trader.ewhyx else state.ewhyxToDeliver,
                    gloyliumToDeliver = if (state.gloyliumToDeliver > trader.gloylium) trader.gloylium else state.gloyliumToDeliver,
                    blieriumToDeliver = if (state.blieriumToDeliver > trader.blierium) trader.blierium else state.blieriumToDeliver,
                    smiathilToDeliver = if (state.smiathilToDeliver > trader.smiathil) trader.smiathil else state.smiathilToDeliver,
                )
            }
        }.launchIn(viewModelScope)
    }

    fun onAction(action: AddDeliveryAction) {
        when(action) {
            is AddDeliveryAction.UpdateYefirum -> _uiState.update { it.copy(yefriumToDeliver = action.quantity) }
            is AddDeliveryAction.UpdateEwhyx -> _uiState.update { it.copy(ewhyxToDeliver = action.quantity) }
            is AddDeliveryAction.UpdateBlierium -> _uiState.update { it.copy(blieriumToDeliver = action.quantity) }
            is AddDeliveryAction.UpdateGloylium -> _uiState.update { it.copy(gloyliumToDeliver = action.quantity) }
            is AddDeliveryAction.UpdateSmiathil -> _uiState.update { it.copy(smiathilToDeliver = action.quantity) }
            is AddDeliveryAction.Save -> save()
        }
    }

    private fun save() {
        val state = _uiState.value

        val isStockEmpty =
            state.yefriumToDeliver <= 0f &&
                    state.ewhyxToDeliver <= 0f &&
                    state.blieriumToDeliver <= 0f &&
                    state.gloyliumToDeliver <= 0f &&
                    state.smiathilToDeliver <= 0f

        if (isStockEmpty) {
            sendEventToUi(AddDeliveryEvent.OnDeliveryError)
            return
        }

        viewModelScope.launch {
            try {
                val newDelivery = Delivery(
                    idDelivery = 0,
                    yefrium = state.yefriumToDeliver,
                    ewhyx = state.ewhyxToDeliver,
                    blierium = state.blieriumToDeliver,
                    gloylium = state.gloyliumToDeliver,
                    smiathil = state.smiathilToDeliver
                )

                deliveriesRepository.create(newDelivery)

                userPreferencesRepository.subtractStock(
                    state.yefriumToDeliver,
                    state.ewhyxToDeliver,
                    state.gloyliumToDeliver,
                    state.blieriumToDeliver,
                    state.smiathilToDeliver
                )
                sendEventToUi(AddDeliveryEvent.OnDeliverySaved)
            } catch (e: Exception) {
                sendEventToUi(AddDeliveryEvent.OnDeliveryError)
            }
        }
    }

    private fun sendEventToUi(event: AddDeliveryEvent) {
        viewModelScope.launch {
            _events.send(event)
        }
    }
}