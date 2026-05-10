package ca.qc.cstj.consortium.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ca.qc.cstj.consortium.R
import kotlinx.datetime.LocalDateTime

@Composable
fun ProductBanner(
    modifier: Modifier = Modifier,
    yefrium: Float,
    ewhyx: Float,
    gloylium: Float,
    blierium: Float,
    smiathil: Float,
    deliveryDate: String? = null,
) {
    Column(
       horizontalAlignment = Alignment.CenterHorizontally,
       modifier = modifier
           .width(330.dp)
           .clip(RoundedCornerShape(16.dp))
           .background(Color.LightGray),
    ) {
        if (deliveryDate != null) {
            Text(
                text = deliveryDate
            )
        }

        Row(
            horizontalArrangement = Arrangement.Center,
        ) {
            Product(yefrium, painterResource(R.drawable.element_ye))
            Product(ewhyx, painterResource(R.drawable.element_ex))
            Product(gloylium, painterResource(R.drawable.element_g))
            Product(blierium, painterResource(R.drawable.element_b))
            Product(smiathil, painterResource(R.drawable.element_sm))
        }
    }
}


@Composable
fun Product(
    quantity: Float,
    image: Painter,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = image,
            contentDescription = image.toString(),
            modifier = modifier
                .size(60.dp)
        )

        Text(
            text = "%.2f".format(quantity)
        )
    }
}