package com.example.ecommerceapp.ui.core.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ecommerceapp.R
@Composable
fun RouteLogo(
    modifier: Modifier = Modifier,
    width: Dp = 217.dp,
    tint: Color? = null
) {
    Image(
        painter = painterResource(id = R.drawable.route_logo),
        contentDescription = "Route",
        modifier = modifier
            .width(width)
            .height(width / 3.08f),
        colorFilter = tint?.let { ColorFilter.tint(it) }
    )
}
