package com.example.dermarhythmai.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.PastelPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple

@Composable
fun LavenderLoadingBar(
    progress: Int,
    modifier: Modifier = Modifier
) {
    val safeProgress = progress.coerceIn(0, 100)

    Column(
        modifier = modifier.fillMaxWidth(0.84f),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(LavenderCard)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(safeProgress / 100f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(PastelPurple, PrimaryPurple)
                        )
                    )
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Loading... $safeProgress%",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = DarkPurple
        )
    }
}
