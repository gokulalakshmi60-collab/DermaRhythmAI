package com.example.dermarhythmai.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Book
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.ShowChart
import androidx.compose.ui.graphics.vector.ImageVector

enum class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    HOME(Screen.HomeDashboard.route, "Home", Icons.Rounded.Home),
    DIARY(Screen.DailySkinDiary.route, "Diary", Icons.Rounded.Book),
    TRENDS(Screen.DayGlowGraph.route, "Trends", Icons.Rounded.ShowChart),
    CARE(Screen.AdvisrCare.route, "Care", Icons.Rounded.AutoAwesome),
    PROFILE(Screen.ProfileSettings.route, "Profile", Icons.Rounded.Person)
}
