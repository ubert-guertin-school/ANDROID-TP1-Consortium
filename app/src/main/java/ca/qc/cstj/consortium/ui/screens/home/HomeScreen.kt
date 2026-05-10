package ca.qc.cstj.consortium.ui.screens.home

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.DoorFront
import androidx.compose.material.icons.filled.Loop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import ca.qc.cstj.consortium.R
import ca.qc.cstj.consortium.core.ObserveAsEvents
import ca.qc.cstj.consortium.ui.components.ProductBanner
import ca.qc.cstj.consortium.ui.screens.deliveries.add.AddDeliveryEvent
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    toDeliveriesScreen: (username: String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    ObserveAsEvents(flow = viewModel.uiEvents) { event ->
        when (event) {
            is HomeEvent.OnNavigateToDeliveriesScreen -> toDeliveriesScreen(uiState.name)
            is HomeEvent.OnShowNameError -> Toast.makeText(context, "Error, the name cannot be empty!", Toast.LENGTH_SHORT).show()
            is HomeEvent.OnStockRefreshed -> Toast.makeText(context, "Stock réapprovisionné !", Toast.LENGTH_SHORT).show()
            is HomeEvent.OnDeliveriesUploaded -> Toast.makeText(context, "Livraisons téléversées avec succès !", Toast.LENGTH_SHORT).show()
        }
    }

    HomeContent(
        uiState = uiState,
        onAction = { viewModel.onAction(it) },
        toDeliveriesScreen = toDeliveriesScreen
    )
}

@Composable
fun HomeContent(
    modifier: Modifier = Modifier,
    uiState: HomeUiState = HomeUiState(),
    toDeliveriesScreen: (username: String) -> Unit,
    onAction: (HomeAction) -> Unit = {},
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(top = 40.dp, bottom = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(R.drawable.consortium),
                contentDescription = stringResource(R.string.app_logo),
                modifier = modifier
                    .size(120.dp)
            )

            Text(
                text = stringResource(R.string.app_name),

                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 40.sp,
                    fontWeight = FontWeight.ExtraBold
                ),
            )
        }


        OutlinedTextField(
            value = uiState.name,
            onValueChange = { onAction(HomeAction.OnUpdateName(it) ) },

            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 30.dp),

            label = {
                Text(text = stringResource(R.string.name))
            },

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text
            ),

            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = stringResource(R.string.account_name_icon)
                )
            },

            isError = uiState.isNameError
        )

        ProductBanner(
            modifier = modifier.padding(top = 10.dp),
            uiState.trader.yefrium,
            uiState.trader.ewhyx,
            uiState.trader.gloylium,
            uiState.trader.blierium,
            uiState.trader.smiathil,
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = modifier
                .padding(0.dp, 50.dp)
        ) {
            HomeButton(
                text = stringResource(R.string.open),
                icon = Icons.Default.DoorFront,
                onClick = { onAction(HomeAction.OpenDeliveriesScreen(uiState.name)) }
            )

            HomeButton(
                text = stringResource(R.string.refresh),
                icon = Icons.Default.Loop,
                onClick = { onAction(HomeAction.OnRefreshProducts) }
            )

            HomeButton(
                text = stringResource(R.string.upload),
                icon = Icons.Default.CloudUpload,
                onClick = { onAction(HomeAction.OnUploadProducts(uiState.name)) }
            )
        }

        Text(
            text = stringResource(R.string.credit)
        )
    }
}


@Composable
fun HomeButton(
    text: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Button (
        onClick = {
            onClick()
        },
        modifier = modifier
            .width(200.dp)
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.DarkGray,
            contentColor = Color.White
        )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = icon.toString(),
            modifier = modifier
                .size(18.dp)
        )

        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            modifier = modifier
                .padding(horizontal = 5.dp)
        )
    }
}
