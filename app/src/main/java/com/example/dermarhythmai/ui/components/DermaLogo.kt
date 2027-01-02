package com.example.dermarhythmai.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.R

/**
 * Original DermaRhythm AI rounded purple D-leaf logo extracted from the reference design.
 */
@Composable
fun DermaLogo(
    modifier: Modifier = Modifier,
    width: Dp = 78.dp,
    height: Dp = 66.dp,
    cornerRadius: Dp = 18.dp
) {
    Image(
        painter = painterResource(id = R.drawable.derma_logo),
        contentDescription = "DermaRhythm AI Logo",
        contentScale = ContentScale.Fit,
        modifier = modifier
            .width(width)
            .height(height)
            .clip(RoundedCornerShape(cornerRadius))
    )
}
