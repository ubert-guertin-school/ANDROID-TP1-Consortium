package ca.qc.cstj.consortium.ui.screens.deliveries.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ca.qc.cstj.consortium.R
import ca.qc.cstj.consortium.core.format
import ca.qc.cstj.consortium.ui.components.ProductBanner

@Composable
fun DeliveriesScreen(
    toNewDeliveryScreen: () -> Unit,
    username: String = "",
    viewModel: ListDeliveriesViewModel = viewModel(),
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold (
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    toNewDeliveryScreen()
                },

                containerColor = Color.DarkGray,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = null
                )
            }
        }
    ) { innerPaddings ->
        DeliveriesScreenContent(username = username, uiState = uiState)
    }
}

@Composable
fun DeliveriesScreenContent(
    username: String,
    uiState: ListDeliveriesUiState = ListDeliveriesUiState(),
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            modifier = modifier.padding(top = 50.dp),

            text = stringResource(R.string.bon_retour, username),

            style = MaterialTheme.typography.displayLarge.copy(
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
            )
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState.deliveries)  {
                ProductBanner(
                    yefrium = it.yefrium,
                    ewhyx = it.ewhyx,
                    gloylium = it.gloylium,
                    blierium = it.blierium,
                    smiathil = it.smiathil,
                    deliveryDate = it.deliveryDate.format()
                )
            }
        }
    }
}