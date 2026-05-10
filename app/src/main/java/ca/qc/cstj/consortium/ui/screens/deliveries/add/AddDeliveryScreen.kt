package ca.qc.cstj.consortium.ui.screens.deliveries.add

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ca.qc.cstj.consortium.R
import ca.qc.cstj.consortium.core.Constants
import ca.qc.cstj.consortium.core.ObserveAsEvents
import ca.qc.cstj.consortium.models.Delivery


@Composable
fun NewDeliveryScreen(
    viewModel: AddDeliveryViewModel = viewModel(),
    toDeliveriesScreen: () -> Unit,
) {
    // DATA
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    // EVENTS
    ObserveAsEvents(flow = viewModel.uiEvents) { event ->
        when (event) {
            is AddDeliveryEvent.OnDeliverySaved -> {
                Toast.makeText(context, "Done, delivery saved!", Toast.LENGTH_SHORT).show()
                toDeliveriesScreen()
            }
            
            is AddDeliveryEvent.OnDeliveryError -> {
                Toast.makeText(context, "Error: Could not save delivery!", Toast.LENGTH_SHORT).show()
            }
        }
    }


    // INTERFACE
    Scaffold (
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    viewModel.onAction(AddDeliveryAction.Save)
                },

                containerColor = Color.DarkGray,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = Icons.Filled.Save,
                    contentDescription = Icons.Filled.Save.toString()
                )
            }
        }
    ) { innerPaddings ->
        NewDeliveryScreenContent(
            uiState = uiState,
            onAction = { viewModel.onAction(it) },
        )
    }
}

@Composable
fun NewDeliveryScreenContent(
    uiState: AddDeliveryUiState,
    onAction: (AddDeliveryAction) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = Modifier.padding(top = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.livraison),
            fontWeight = FontWeight.ExtraBold,
            fontSize = 30.sp
        )

        SlideElement(
            name = stringResource(R.string.yefrium),
            quantity = uiState.yefriumToDeliver,
            maxQuantity = uiState.yefriumStock,
            image = painterResource(R.drawable.element_ye),
            onChange = { newValue -> onAction(AddDeliveryAction.UpdateYefirum(newValue)) }
        )


        SlideElement(
            name = stringResource(R.string.ewhyx),
            quantity = uiState.ewhyxToDeliver,
            maxQuantity = uiState.ewhyxStock,
            image = painterResource(R.drawable.element_ex),
            onChange = { newValue -> onAction(AddDeliveryAction.UpdateEwhyx(newValue)) }
        )

        SlideElement(
            name = stringResource(R.string.gloylium),
            quantity = uiState.gloyliumToDeliver,
            maxQuantity = uiState.gloyliumStock,
            image = painterResource(R.drawable.element_g),
            onChange = { newValue -> onAction(AddDeliveryAction.UpdateGloylium(newValue)) }
        )

        SlideElement(
            name = stringResource(R.string.blierium),
            quantity = uiState.blieriumToDeliver,
            maxQuantity = uiState.blieriumStock,
            image = painterResource(R.drawable.element_b),
            onChange = { newValue -> onAction(AddDeliveryAction.UpdateBlierium(newValue)) }
        )

        SlideElement(
            name = stringResource(R.string.smiathil),
            quantity = uiState.smiathilToDeliver,
            maxQuantity = uiState.smiathilStock,
            image = painterResource(R.drawable.element_sm),
            onChange = { newValue -> onAction(AddDeliveryAction.UpdateSmiathil(newValue)) }
        )
    }
}

@Composable
fun SlideElement(
    name: String,
    quantity: Float,
    maxQuantity: Float,
    image: Painter,
    onChange: (Float) -> Unit,
) {
    val safeMax = if (maxQuantity > 0f) maxQuantity else 1f
    val isEnabled = maxQuantity > 0f

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 10.dp)
        ) {
            Text(
                text = name,
                fontWeight = FontWeight.Bold
            )

            Image(
                painter = image,
                contentDescription = name,
                modifier = Modifier
                    .size(70.dp)
                    .padding(0.dp),
            )

            Text(text = "%.2f".format(if (isEnabled) quantity else 0f))
        }

        Slider(
            value = if (isEnabled) quantity else 0f,
            valueRange = 0f..safeMax,
            onValueChange = { newValue -> onChange(newValue) },
            enabled = isEnabled,

            // Un peu de style lorsque le slider est disable ou enable
            colors = SliderDefaults.colors(
                thumbColor = if (isEnabled) Color.DarkGray else Color.LightGray,
                activeTrackColor = if (isEnabled) Color.DarkGray else Color.LightGray,
                inactiveTrackColor = Color.LightGray
            ),
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}