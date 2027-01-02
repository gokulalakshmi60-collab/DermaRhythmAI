package com.example.dermarhythmai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dermarhythmai.data.model.DiaryEntry
import com.example.dermarhythmai.ui.components.DermaRhythmTopBar
import com.example.dermarhythmai.ui.components.LavenderSurfaceCard
import com.example.dermarhythmai.ui.components.MonthlyLavenderCalendar
import com.example.dermarhythmai.ui.components.PrimaryLavenderButton
import com.example.dermarhythmai.ui.components.SoftSecondaryButton
import com.example.dermarhythmai.ui.theme.DarkPurple
import com.example.dermarhythmai.ui.theme.LavenderCard
import com.example.dermarhythmai.ui.theme.LavenderMist
import com.example.dermarhythmai.ui.theme.MutedPurple
import com.example.dermarhythmai.ui.theme.PrimaryPurple
import com.example.dermarhythmai.ui.theme.SoftLavender
import com.example.dermarhythmai.util.DateUtils
import java.util.Calendar

/**
 * Screen 15 — Daily Skin Diary Screen with monthly selectable calendar and preview card.
 */
@Composable
fun DailySkinDiaryScreen(
    selectedDateKey: String,
    entries: Map<String, DiaryEntry>,
    isLockEnabled: Boolean,
    isUnlocked: Boolean,
    onSelectDate: (String) -> Unit,
    onWriteDiaryClick: () -> Unit,
    onOpenPrivateDiaryClick: () -> Unit
) {
    val cal = remember { Calendar.getInstance() }
    var displayYear by remember { mutableIntStateOf(cal.get(Calendar.YEAR)) }
    var displayMonth by remember { mutableIntStateOf(cal.get(Calendar.MONTH)) }
    val selectedEntry = entries[selectedDateKey]
    val needsUnlock = isLockEnabled && !isUnlocked

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(top = 12.dp, bottom = 104.dp)
    ) {
        DermaRhythmTopBar(
            title = "Daily Skin Diary",
            subtitle = "Personal reflections & notes",
            trailingContent = {
                if (isLockEnabled) {
                    Icon(Icons.Rounded.Lock, contentDescription = "Protected", tint = PrimaryPurple)
                }
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        MonthlyLavenderCalendar(
            year = displayYear,
            monthZeroIndexed = displayMonth,
            selectedDateKey = selectedDateKey,
            markedDateKeys = entries.keys,
            onPreviousMonth = {
                if (displayMonth == 0) {
                    displayMonth = 11
                    displayYear -= 1
                } else {
                    displayMonth -= 1
                }
            },
            onNextMonth = {
                if (displayMonth == 11) {
                    displayMonth = 0
                    displayYear += 1
                } else {
                    displayMonth += 1
                }
            },
            onSelectDate = onSelectDate
        )

        Spacer(modifier = Modifier.height(16.dp))

        LavenderSurfaceCard(containerColor = LavenderCard) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = DateUtils.formatDisplay(selectedDateKey),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = DarkPurple
                )
                if (selectedEntry != null && selectedEntry.skinFeelings.isNotEmpty()) {
                    Text(
                        text = selectedEntry.skinFeelings.joinToString(" • "),
                        style = MaterialTheme.typography.labelSmall,
                        color = PrimaryPurple
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            when {
                needsUnlock && selectedEntry != null -> {
                    Text(
                        text = "This entry is protected by your diary PIN. Unlock to view or edit.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedPurple
                    )
                }
                selectedEntry != null -> {
                    Text(
                        text = selectedEntry.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = DarkPurple
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = selectedEntry.content,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedPurple
                    )
                }
                else -> {
                    Text(
                        text = "No reflection recorded for this date yet. Tap Write Diary to add a gentle note.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedPurple
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        PrimaryLavenderButton(
            text = "Write Diary",
            onClick = if (needsUnlock) onOpenPrivateDiaryClick else onWriteDiaryClick
        )
        Spacer(modifier = Modifier.height(10.dp))
        SoftSecondaryButton(
            text = if (isLockEnabled) "Open Private Diary" else "Set Diary PIN Lock",
            onClick = onOpenPrivateDiaryClick
        )

        Spacer(modifier = Modifier.height(10.dp))
        LavenderSurfaceCard(containerColor = LavenderMist) {
            Text(
                text = "Dots indicate saved diary reflections. Selected date is highlighted in primary purple.",
                style = MaterialTheme.typography.labelSmall,
                color = MutedPurple
            )
        }
    }
}
