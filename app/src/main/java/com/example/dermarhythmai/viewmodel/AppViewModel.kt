package com.example.dermarhythmai.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.dermarhythmai.data.model.ChatMessage
import com.example.dermarhythmai.data.model.ComparisonRecord
import com.example.dermarhythmai.data.model.DailyHabitsRecord
import com.example.dermarhythmai.data.model.DiaryEntry
import com.example.dermarhythmai.data.model.MoodRecord
import com.example.dermarhythmai.data.model.MoodType
import com.example.dermarhythmai.data.model.NotificationPreferences
import com.example.dermarhythmai.data.model.RoutineTask
import com.example.dermarhythmai.data.model.SkinAnalysisResult
import com.example.dermarhythmai.data.model.SkinType
import com.example.dermarhythmai.data.model.UserProfile
import com.example.dermarhythmai.data.repository.DermaRhythmRepository
import com.example.dermarhythmai.util.DateUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

data class AppUiState(
    val userProfile: UserProfile = UserProfile(),
    val isLoggedIn: Boolean = false,
    val isGuestMode: Boolean = false,
    val hasCompletedOnboarding: Boolean = false,
    val rememberedEmail: String = "",
    val hasRegisteredAccount: Boolean = false,
    val isDiaryLockEnabled: Boolean = false,
    val isDiaryUnlocked: Boolean = false,
    val selectedDiaryDateKey: String = DateUtils.todayKey(),
    val pendingSkinCheckPhotoPath: String? = null,
    val latestAnalysisResult: SkinAnalysisResult? = null,
    val skinChecks: List<SkinAnalysisResult> = emptyList(),
    val diaryEntries: Map<String, DiaryEntry> = emptyMap(),
    val moodRecords: Map<String, MoodRecord> = emptyMap(),
    val habitsByDate: Map<String, DailyHabitsRecord> = emptyMap(),
    val morningTasks: List<RoutineTask> = emptyList(),
    val nightTasks: List<RoutineTask> = emptyList(),
    val savedComparisons: List<ComparisonRecord> = emptyList(),
    val chatMessages: List<ChatMessage> = emptyList(),
    val notificationPrefs: NotificationPreferences = NotificationPreferences(),
    val selectedTrendRangeDays: Int = 7
)

/**
 * Shared MVVM ViewModel driving all 30 DermaRhythm AI screens with persistent
 * local state stored via [DermaRhythmRepository].
 */
class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = DermaRhythmRepository.getInstance(application)
    private val today = DateUtils.todayKey()

    private val _uiState = MutableStateFlow(
        AppUiState(
            userProfile = if (repository.localStore.isGuestSession()) {
                UserProfile(
                    id = "guest-local",
                    fullName = "Guest User",
                    preferredName = "Guest",
                    email = ""
                )
            } else {
                repository.getUserProfile()
            },
            isLoggedIn = repository.localStore.isLoggedIn(),
            isGuestMode = repository.localStore.isGuestSession(),
            hasCompletedOnboarding = repository.localStore.hasCompletedOnboarding(),
            rememberedEmail = repository.localStore.getRememberedEmail(),
            hasRegisteredAccount = repository.localStore.hasRegisteredAccount(),
            isDiaryLockEnabled = repository.localStore.isDiaryLockEnabled(),
            skinChecks = repository.getSkinChecks(),
            latestAnalysisResult = repository.getSkinChecks().lastOrNull(),
            diaryEntries = repository.getDiaryEntries(),
            moodRecords = repository.getMoodRecords(),
            habitsByDate = repository.getHabits(),
            morningTasks = repository.getMorningRoutineTemplate(
                repository.localStore.loadRoutineCompletion(today, isMorning = true)
            ),
            nightTasks = repository.getNightRoutineTemplate(
                repository.localStore.loadRoutineCompletion(today, isMorning = false)
            ),
            savedComparisons = repository.getComparisons(),
            chatMessages = repository.getInitialChatMessages(),
            notificationPrefs = repository.getNotificationPrefs()
        )
    )
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    // --- Authentication (Demo local hashed auth) ---

    fun completeOnboarding() {
        repository.localStore.setOnboardingCompleted(true)
        _uiState.update { it.copy(hasCompletedOnboarding = true) }
    }

    fun continueAsGuest() {
        repository.localStore.setLoggedIn(false)
        repository.localStore.setGuestSession(true)
        repository.localStore.setOnboardingCompleted(true)
        _uiState.update {
            it.copy(
                isLoggedIn = false,
                isGuestMode = true,
                hasCompletedOnboarding = true,
                isDiaryUnlocked = false,
                userProfile = UserProfile(
                    id = "guest-local",
                    fullName = "Guest User",
                    preferredName = "Guest",
                    email = ""
                )
            )
        }
    }

    fun registerAccount(fullName: String, email: String, password: String) {
        repository.localStore.saveAuthAccount(email, password)
        val firstWord = fullName.trim().substringBefore(" ").ifBlank { "Friend" }
        val updatedProfile = _uiState.value.userProfile.copy(
            id = "user-${System.currentTimeMillis()}",
            fullName = fullName.trim(),
            preferredName = firstWord,
            email = email.trim()
        )
        repository.saveUserProfile(updatedProfile)
        repository.localStore.setGuestSession(false)
        repository.localStore.setLoggedIn(true)
        repository.localStore.setOnboardingCompleted(true)
        repository.localStore.setRememberedEmail(email.trim())
        _uiState.update {
            it.copy(
                userProfile = updatedProfile,
                isLoggedIn = true,
                isGuestMode = false,
                hasCompletedOnboarding = true,
                hasRegisteredAccount = true,
                rememberedEmail = email.trim()
            )
        }
    }

    fun loginDemo(email: String, password: String, rememberMe: Boolean): Result<Unit> {
        val store = repository.localStore
        val isValid = if (store.hasRegisteredAccount()) {
            store.verifyAuthAccount(email, password)
        } else {
            // Allow first-time demo sign-in with any valid email + 6+ char password
            true
        }
        if (!isValid) {
            return Result.failure(IllegalArgumentException("Email or password did not match your demo account."))
        }
        store.setGuestSession(false)
        store.setLoggedIn(true)
        store.setOnboardingCompleted(true)
        store.setRememberedEmail(if (rememberMe) email.trim() else "")
        val baseProfile = repository.getUserProfile()
        val updatedProfile = baseProfile.copy(email = email.trim())
        repository.saveUserProfile(updatedProfile)
        _uiState.update {
            it.copy(
                userProfile = updatedProfile,
                isLoggedIn = true,
                isGuestMode = false,
                hasCompletedOnboarding = true,
                rememberedEmail = if (rememberMe) email.trim() else ""
            )
        }
        return Result.success(Unit)
    }

    fun logOut() {
        repository.localStore.setLoggedIn(false)
        repository.localStore.setGuestSession(false)
        _uiState.update {
            it.copy(
                isLoggedIn = false,
                isGuestMode = false,
                isDiaryUnlocked = false,
                userProfile = repository.getUserProfile()
            )
        }
    }

    // --- Profile & Onboarding Setup ---

    fun updateProfileDetails(
        fullName: String,
        preferredName: String,
        dateOfBirth: String,
        avatarPath: String?
    ) {
        val updated = _uiState.value.userProfile.copy(
            fullName = fullName.trim(),
            preferredName = preferredName.trim().ifBlank { fullName.trim().substringBefore(" ") },
            dateOfBirth = dateOfBirth.trim(),
            avatarPath = avatarPath ?: _uiState.value.userProfile.avatarPath
        )
        repository.saveUserProfile(updated)
        _uiState.update { it.copy(userProfile = updated) }
    }

    fun updateBasicInformation(
        age: Int,
        gender: String,
        primaryGoal: String,
        trackingGoals: Set<String>
    ) {
        val updated = _uiState.value.userProfile.copy(
            age = age,
            gender = gender,
            primaryGoal = primaryGoal.trim(),
            trackingGoals = trackingGoals
        )
        repository.saveUserProfile(updated)
        _uiState.update { it.copy(userProfile = updated) }
    }

    fun updateSkinType(skinType: SkinType) {
        val updated = _uiState.value.userProfile.copy(skinType = skinType)
        repository.saveUserProfile(updated)
        _uiState.update { it.copy(userProfile = updated) }
    }

    // --- Skin Check & Mock AI Analysis ---

    fun setCapturedSkinPhoto(photoPath: String) {
        val seed = Random(System.currentTimeMillis())
        val textureScore = seed.nextInt(68, 88)
        val rednessScore = seed.nextInt(18, 42)
        val dateKey = DateUtils.todayKey()
        val demoResult = SkinAnalysisResult(
            id = "check-${System.currentTimeMillis()}",
            dateKey = dateKey,
            dateLabel = "Today • ${DateUtils.formatShort(dateKey)}",
            photoPath = photoPath,
            visibleTextureScore = textureScore,
            visibleTextureLabel = if (textureScore >= 78) "Smooth appearance (demo)" else "Balanced texture (demo)",
            visibleRednessScore = rednessScore,
            visibleRednessLabel = if (rednessScore <= 28) "Low redness (demo)" else "Mild redness (demo)",
            skinComfortScore = if (textureScore >= 78) 5 else 4,
            lightingConsistency = "Review lighting consistency",
            summary = "Sample demonstration summary generated locally. Connect the Python REST API for future analysis.",
            isSampleData = true
        )
        _uiState.update {
            it.copy(
                pendingSkinCheckPhotoPath = photoPath,
                latestAnalysisResult = demoResult
            )
        }
    }

    fun saveLatestSkinCheck() {
        val result = _uiState.value.latestAnalysisResult ?: return
        val existing = _uiState.value.skinChecks.filterNot { it.id == result.id }
        val updated = existing + result
        repository.saveSkinChecks(updated)
        _uiState.update { it.copy(skinChecks = updated) }
    }

    // --- Diary & PIN Protection ---

    fun selectDiaryDate(dateKey: String) {
        _uiState.update { it.copy(selectedDiaryDateKey = dateKey) }
    }

    fun saveDiaryEntry(
        dateKey: String,
        title: String,
        content: String,
        skinFeelings: Set<String>,
        linkedSkinCheckId: String?
    ) {
        val entry = DiaryEntry(
            id = _uiState.value.diaryEntries[dateKey]?.id ?: "diary-${System.currentTimeMillis()}",
            dateKey = dateKey,
            title = title.trim().ifBlank { "Daily reflection" },
            content = content.trim(),
            skinFeelings = skinFeelings,
            linkedSkinCheckId = linkedSkinCheckId,
            updatedAtLabel = DateUtils.currentTimeLabel()
        )
        val updated = _uiState.value.diaryEntries.toMutableMap().apply { put(dateKey, entry) }
        repository.saveDiaryEntries(updated)
        _uiState.update { it.copy(diaryEntries = updated, selectedDiaryDateKey = dateKey) }
    }

    fun setupDiaryPin(pin: String) {
        repository.localStore.setDiaryPin(pin)
        _uiState.update { it.copy(isDiaryLockEnabled = true, isDiaryUnlocked = true) }
    }

    fun unlockDiaryWithPin(pin: String): Boolean {
        val ok = repository.localStore.verifyDiaryPin(pin)
        if (ok) _uiState.update { it.copy(isDiaryUnlocked = true) }
        return ok
    }

    fun resetDiaryPin() {
        repository.localStore.clearDiaryPin()
        _uiState.update { it.copy(isDiaryLockEnabled = false, isDiaryUnlocked = false) }
    }

    fun setDiaryLockEnabled(enabled: Boolean) {
        repository.localStore.setDiaryLockEnabled(enabled)
        _uiState.update {
            it.copy(
                isDiaryLockEnabled = repository.localStore.isDiaryLockEnabled(),
                isDiaryUnlocked = if (!enabled) true else it.isDiaryUnlocked
            )
        }
    }

    // --- Mood Tracking ---

    fun saveMoodRecord(dateKey: String, mood: MoodType, factors: Set<String>, note: String) {
        val record = MoodRecord(
            dateKey = dateKey,
            mood = mood,
            factors = factors,
            note = note.trim()
        )
        val updated = _uiState.value.moodRecords.toMutableMap().apply { put(dateKey, record) }
        repository.saveMoodRecords(updated)
        _uiState.update { it.copy(moodRecords = updated) }
    }

    // --- Trends ---

    fun selectTrendRange(days: Int) {
        _uiState.update { it.copy(selectedTrendRangeDays = days) }
    }

    // --- GoCompare ---

    fun saveComparison(firstCheckId: String, secondCheckId: String, note: String) {
        val record = ComparisonRecord(
            id = "cmp-${System.currentTimeMillis()}",
            firstCheckId = firstCheckId,
            secondCheckId = secondCheckId,
            savedDateLabel = DateUtils.formatDisplay(DateUtils.todayKey()),
            note = note
        )
        val updated = _uiState.value.savedComparisons + record
        repository.saveComparisons(updated)
        _uiState.update { it.copy(savedComparisons = updated) }
    }

    // --- Advisr Care Chat ---

    fun sendChatMessage(prompt: String) {
        val trimmed = prompt.trim()
        if (trimmed.isEmpty()) return
        val userMsg = ChatMessage(
            id = "user-${System.currentTimeMillis()}",
            text = trimmed,
            isFromUser = true,
            timestampLabel = DateUtils.currentTimeLabel()
        )
        val latestMood = _uiState.value.moodRecords.maxByOrNull { it.key }?.value?.mood?.label
        val todayHabits = _uiState.value.habitsByDate[DateUtils.todayKey()]
        val aiReply = repository.generateDemoCareReply(
            prompt = trimmed,
            profile = _uiState.value.userProfile,
            diaryCount = _uiState.value.diaryEntries.size,
            latestMood = latestMood,
            latestHabits = todayHabits
        )
        _uiState.update {
            it.copy(chatMessages = it.chatMessages + userMsg + aiReply)
        }
    }

    // --- Daily Habits ---

    fun getTodayHabits(): DailyHabitsRecord {
        val key = DateUtils.todayKey()
        return _uiState.value.habitsByDate[key] ?: DailyHabitsRecord(dateKey = key)
    }

    fun saveDailyHabits(record: DailyHabitsRecord) {
        val saved = record.copy(isSaved = true)
        val updated = _uiState.value.habitsByDate.toMutableMap().apply { put(saved.dateKey, saved) }
        repository.saveHabits(updated)
        _uiState.update { it.copy(habitsByDate = updated) }
    }

    // --- Morning & Night Skincare Routines ---

    fun toggleRoutineTask(taskId: String, isMorning: Boolean) {
        val key = DateUtils.todayKey()
        val current = if (isMorning) _uiState.value.morningTasks else _uiState.value.nightTasks
        val updated = current.map { task ->
            if (task.id == taskId) task.copy(isCompleted = !task.isCompleted) else task
        }
        val completedIds = updated.filter { it.isCompleted }.map { it.id }.toSet()
        repository.localStore.saveRoutineCompletion(key, isMorning, completedIds)
        _uiState.update {
            if (isMorning) it.copy(morningTasks = updated) else it.copy(nightTasks = updated)
        }
    }

    fun completeRemainingRoutineTasks(isMorning: Boolean) {
        val key = DateUtils.todayKey()
        val current = if (isMorning) _uiState.value.morningTasks else _uiState.value.nightTasks
        val updated = current.map { it.copy(isCompleted = true) }
        val completedIds = updated.map { it.id }.toSet()
        repository.localStore.saveRoutineCompletion(key, isMorning, completedIds)
        _uiState.update {
            if (isMorning) it.copy(morningTasks = updated) else it.copy(nightTasks = updated)
        }
    }

    // --- Notifications ---

    fun saveNotificationPreferences(prefs: NotificationPreferences) {
        repository.saveNotificationPrefs(prefs)
        _uiState.update { it.copy(notificationPrefs = prefs) }
    }

    // --- Export ---

    fun exportUserDataJson(): String = repository.localStore.exportAllDataJson()
}
