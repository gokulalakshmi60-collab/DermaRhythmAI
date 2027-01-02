package com.example.dermarhythmai.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dermarhythmai.ui.components.DermaRhythmBottomBar
import com.example.dermarhythmai.ui.screens.AdvisrCareScreen
import com.example.dermarhythmai.ui.screens.BasicInformationScreen
import com.example.dermarhythmai.ui.screens.CorrelationScreen
import com.example.dermarhythmai.ui.screens.CreateAccountScreen
import com.example.dermarhythmai.ui.screens.DailyHabitsScreen
import com.example.dermarhythmai.ui.screens.DailySkinDiaryScreen
import com.example.dermarhythmai.ui.screens.DayGlowGraphScreen
import com.example.dermarhythmai.ui.screens.DayMoodCalendarScreen
import com.example.dermarhythmai.ui.screens.DiaryPasswordScreen
import com.example.dermarhythmai.ui.screens.ForgotPasswordScreen
import com.example.dermarhythmai.ui.screens.GoCompareScreen
import com.example.dermarhythmai.ui.screens.HomeScreen
import com.example.dermarhythmai.ui.screens.LoginScreen
import com.example.dermarhythmai.ui.screens.MoodTrendScreen
import com.example.dermarhythmai.ui.screens.MorningRoutineScreen
import com.example.dermarhythmai.ui.screens.NightRoutineScreen
import com.example.dermarhythmai.ui.screens.NotificationsScreen
import com.example.dermarhythmai.ui.screens.OnboardingScreenOne
import com.example.dermarhythmai.ui.screens.OnboardingScreenThree
import com.example.dermarhythmai.ui.screens.OnboardingScreenTwo
import com.example.dermarhythmai.ui.screens.ProfileDetailsScreen
import com.example.dermarhythmai.ui.screens.ProfileSettingsScreen
import com.example.dermarhythmai.ui.screens.SkinAnalysisResultScreen
import com.example.dermarhythmai.ui.screens.SkinCheckScreen
import com.example.dermarhythmai.ui.screens.SkinTrendScreen
import com.example.dermarhythmai.ui.screens.SkinTypeSelectionScreen
import com.example.dermarhythmai.ui.screens.SplashScreen
import com.example.dermarhythmai.ui.screens.TodaysMoodScreen
import com.example.dermarhythmai.ui.screens.WelcomeScreen
import com.example.dermarhythmai.ui.screens.WriteDiaryScreen
import com.example.dermarhythmai.util.DateUtils
import com.example.dermarhythmai.viewmodel.AppViewModel

/**
 * Centralized Navigation Compose graph integrating all 30 DermaRhythm AI screens.
 */
@Composable
fun DermaRhythmNavGraph(
    appViewModel: AppViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by appViewModel.uiState.collectAsState()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute in Screen.bottomBarRoutes
    var selectedMoodDateKey by remember { mutableStateOf(DateUtils.todayKey()) }

    Box(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            enterTransition = {
                fadeIn(tween(220)) + slideInHorizontally(tween(220)) { it / 16 }
            },
            exitTransition = { fadeOut(tween(180)) },
            popEnterTransition = {
                fadeIn(tween(200)) + slideInHorizontally(tween(200)) { -it / 16 }
            },
            popExitTransition = {
                fadeOut(tween(180)) + slideOutHorizontally(tween(180)) { it / 16 }
            }
        ) {
            // 01. Splash
            composable(Screen.Splash.route) {
                SplashScreen(
                    onSplashFinished = {
                        val dest = when {
                            uiState.isLoggedIn || uiState.isGuestMode -> Screen.HomeDashboard.route
                            uiState.hasCompletedOnboarding -> Screen.Login.route
                            else -> Screen.Welcome.route
                        }
                        navController.navigate(dest) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 02. Welcome
            composable(Screen.Welcome.route) {
                WelcomeScreen(
                    onGetStartedClick = {
                        navController.navigate(Screen.OnboardingSkinAnalysis.route) {
                            launchSingleTop = true
                        }
                    },
                    onLoginClick = {
                        navController.navigate(Screen.Login.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 03. Onboarding One
            composable(Screen.OnboardingSkinAnalysis.route) {
                OnboardingScreenOne(
                    onNextClick = {
                        navController.navigate(Screen.OnboardingProgressTracking.route) {
                            launchSingleTop = true
                        }
                    },
                    onSkipClick = {
                        appViewModel.completeOnboarding()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Welcome.route) { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 04. Onboarding Two
            composable(Screen.OnboardingProgressTracking.route) {
                OnboardingScreenTwo(
                    onNextClick = {
                        navController.navigate(Screen.OnboardingPersonalDiary.route) {
                            launchSingleTop = true
                        }
                    },
                    onSkipClick = {
                        appViewModel.completeOnboarding()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Welcome.route) { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 05. Onboarding Three
            composable(Screen.OnboardingPersonalDiary.route) {
                OnboardingScreenThree(
                    onGetStartedClick = {
                        appViewModel.completeOnboarding()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Welcome.route) { inclusive = false }
                            launchSingleTop = true
                        }
                    },
                    onSkipClick = {
                        appViewModel.completeOnboarding()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Welcome.route) { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 06. Login
            composable(Screen.Login.route) {
                LoginScreen(
                    rememberedEmail = uiState.rememberedEmail,
                    onForgotPasswordClick = {
                        navController.navigate(Screen.ForgotPassword.route) {
                            launchSingleTop = true
                        }
                    },
                    onCreateAccountClick = {
                        navController.navigate(Screen.CreateAccount.route) {
                            launchSingleTop = true
                        }
                    },
                    onAttemptLogin = { email, password, remember ->
                        appViewModel.loginDemo(email, password, remember)
                    },
                    onLoginSuccess = {
                        navController.navigate(Screen.HomeDashboard.route) {
                            popUpTo(0) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onContinueAsGuestClick = {
                        appViewModel.continueAsGuest()
                        navController.navigate(Screen.HomeDashboard.route) {
                            popUpTo(0) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 07. Create Account
            composable(Screen.CreateAccount.route) {
                CreateAccountScreen(
                    onBackClick = { navController.popBackStack() },
                    onLoginLinkClick = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    onRegisterSuccess = { name, email, pass ->
                        appViewModel.registerAccount(name, email, pass)
                        navController.navigate(Screen.ProfileDetails.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 08. Forgot Password
            composable(Screen.ForgotPassword.route) {
                ForgotPasswordScreen(
                    onBackToLoginClick = { navController.popBackStack() }
                )
            }

            // 09. Profile Details
            composable(Screen.ProfileDetails.route) {
                ProfileDetailsScreen(
                    userProfile = uiState.userProfile,
                    onBackClick = { navController.popBackStack() },
                    onContinueClick = { fullName, preferredName, dob, avatarPath ->
                        appViewModel.updateProfileDetails(fullName, preferredName, dob, avatarPath)
                        navController.navigate(Screen.BasicInformation.route)
                    }
                )
            }

            // 10. Basic Information
            composable(Screen.BasicInformation.route) {
                BasicInformationScreen(
                    userProfile = uiState.userProfile,
                    onBackClick = { navController.popBackStack() },
                    onContinueClick = { age, gender, goal, goals ->
                        appViewModel.updateBasicInformation(age, gender, goal, goals)
                        navController.navigate(Screen.SkinTypeSelection.route)
                    }
                )
            }

            // 11. Skin Type Selection
            composable(Screen.SkinTypeSelection.route) {
                SkinTypeSelectionScreen(
                    initialSkinType = uiState.userProfile.skinType,
                    onBackClick = { navController.popBackStack() },
                    onFinishSetupClick = { skinType ->
                        appViewModel.updateSkinType(skinType)
                        navController.navigate(Screen.HomeDashboard.route) {
                            popUpTo(0) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 12. Home Dashboard
            composable(Screen.HomeDashboard.route) {
                HomeScreen(
                    userProfile = uiState.userProfile,
                    todayHabits = appViewModel.getTodayHabits(),
                    latestSkinCheck = uiState.latestAnalysisResult,
                    onSaveHabits = appViewModel::saveDailyHabits,
                    onStartSkinCheckClick = { navController.navigate(Screen.StartSkinCheck.route) },
                    onDiaryClick = { navController.navigate(Screen.DailySkinDiary.route) },
                    onDayMoodClick = { navController.navigate(Screen.DayMoodCalendar.route) },
                    onDayGlowClick = { navController.navigate(Screen.DayGlowGraph.route) },
                    onGoCompareClick = { navController.navigate(Screen.GoCompare.route) },
                    onAdvisrCareClick = { navController.navigate(Screen.AdvisrCare.route) },
                    onDailyHabitsClick = { navController.navigate(Screen.DailyHabits.route) },
                    onMorningRoutineClick = { navController.navigate(Screen.MorningRoutine.route) },
                    onNightRoutineClick = { navController.navigate(Screen.NightRoutine.route) },
                    onNotificationsClick = { navController.navigate(Screen.Notifications.route) },
                    onProfileClick = { navController.navigate(Screen.ProfileSettings.route) },
                    onSkinTrendClick = { navController.navigate(Screen.SkinTrend.route) },
                    onMoodTrendClick = { navController.navigate(Screen.MoodTrend.route) },
                    onCorrelationClick = { navController.navigate(Screen.SkinMoodCorrelation.route) }
                )
            }

            // 13. Start Skin Check
            composable(Screen.StartSkinCheck.route) {
                SkinCheckScreen(
                    existingPhotoPath = uiState.pendingSkinCheckPhotoPath,
                    onBackClick = { navController.popBackStack() },
                    onPhotoCaptured = appViewModel::setCapturedSkinPhoto,
                    onProceedToResult = { navController.navigate(Screen.SkinAnalysisResult.route) }
                )
            }

            // 14. AI Skin Analysis Result
            composable(Screen.SkinAnalysisResult.route) {
                SkinAnalysisResultScreen(
                    result = uiState.latestAnalysisResult,
                    onBackClick = { navController.popBackStack() },
                    onSaveClick = appViewModel::saveLatestSkinCheck,
                    onCompareProgressClick = { navController.navigate(Screen.GoCompare.route) }
                )
            }

            // 15. Daily Skin Diary
            composable(Screen.DailySkinDiary.route) {
                DailySkinDiaryScreen(
                    selectedDateKey = uiState.selectedDiaryDateKey,
                    entries = uiState.diaryEntries,
                    isLockEnabled = uiState.isDiaryLockEnabled,
                    isUnlocked = uiState.isDiaryUnlocked,
                    onSelectDate = appViewModel::selectDiaryDate,
                    onWriteDiaryClick = { navController.navigate(Screen.WriteDiary.route) },
                    onOpenPrivateDiaryClick = { navController.navigate(Screen.DiaryPasswordProtection.route) }
                )
            }

            // 16. Diary Password Protection
            composable(Screen.DiaryPasswordProtection.route) {
                DiaryPasswordScreen(
                    isPinConfigured = uiState.isDiaryLockEnabled,
                    onBackClick = { navController.popBackStack() },
                    onSetupPin = appViewModel::setupDiaryPin,
                    onVerifyPin = appViewModel::unlockDiaryWithPin,
                    onResetPin = appViewModel::resetDiaryPin,
                    onUnlockedSuccess = {
                        navController.popBackStack()
                    }
                )
            }

            // 17. Write Diary
            composable(Screen.WriteDiary.route) {
                WriteDiaryScreen(
                    selectedDateKey = uiState.selectedDiaryDateKey,
                    existingEntry = uiState.diaryEntries[uiState.selectedDiaryDateKey],
                    latestSkinCheck = uiState.skinChecks.lastOrNull(),
                    onBackClick = { navController.popBackStack() },
                    onSaveEntry = { title, content, feelings, linkedId ->
                        appViewModel.saveDiaryEntry(
                            dateKey = uiState.selectedDiaryDateKey,
                            title = title,
                            content = content,
                            skinFeelings = feelings,
                            linkedSkinCheckId = linkedId
                        )
                        navController.popBackStack()
                    }
                )
            }

            // 18. DayMood Calendar
            composable(Screen.DayMoodCalendar.route) {
                DayMoodCalendarScreen(
                    moodRecords = uiState.moodRecords,
                    onBackClick = { navController.popBackStack() },
                    onLogMoodClick = { dateKey ->
                        selectedMoodDateKey = dateKey
                        navController.navigate(Screen.TodaysMood.route)
                    }
                )
            }

            // 19. Today's Mood
            composable(Screen.TodaysMood.route) {
                TodaysMoodScreen(
                    dateKey = selectedMoodDateKey,
                    existingMood = uiState.moodRecords[selectedMoodDateKey],
                    onBackClick = { navController.popBackStack() },
                    onSaveMood = { mood, factors, note ->
                        appViewModel.saveMoodRecord(selectedMoodDateKey, mood, factors, note)
                        navController.popBackStack()
                    }
                )
            }

            // 20. DayGlow Graph
            composable(Screen.DayGlowGraph.route) {
                DayGlowGraphScreen(
                    selectedRangeDays = uiState.selectedTrendRangeDays,
                    skinChecks = uiState.skinChecks,
                    onSelectRangeDays = appViewModel::selectTrendRange,
                    onMoodTrendClick = { navController.navigate(Screen.MoodTrend.route) },
                    onSkinTrendClick = { navController.navigate(Screen.SkinTrend.route) },
                    onCorrelationClick = { navController.navigate(Screen.SkinMoodCorrelation.route) }
                )
            }

            // 21. Mood Trend
            composable(Screen.MoodTrend.route) {
                MoodTrendScreen(
                    selectedRangeDays = uiState.selectedTrendRangeDays,
                    moodRecords = uiState.moodRecords,
                    onSelectRangeDays = appViewModel::selectTrendRange,
                    onBackClick = { navController.popBackStack() }
                )
            }

            // 22. Skin Trend
            composable(Screen.SkinTrend.route) {
                SkinTrendScreen(
                    selectedRangeDays = uiState.selectedTrendRangeDays,
                    skinChecks = uiState.skinChecks,
                    onSelectRangeDays = appViewModel::selectTrendRange,
                    onBackClick = { navController.popBackStack() }
                )
            }

            // 23. Skin & Mood Correlation
            composable(Screen.SkinMoodCorrelation.route) {
                CorrelationScreen(
                    selectedRangeDays = uiState.selectedTrendRangeDays,
                    skinChecks = uiState.skinChecks,
                    moodRecords = uiState.moodRecords,
                    onSelectRangeDays = appViewModel::selectTrendRange,
                    onBackClick = { navController.popBackStack() },
                    onViewDiaryClick = { navController.navigate(Screen.DailySkinDiary.route) }
                )
            }

            // 24. GoCompare
            composable(Screen.GoCompare.route) {
                GoCompareScreen(
                    skinChecks = uiState.skinChecks,
                    onBackClick = { navController.popBackStack() },
                    onSaveComparison = appViewModel::saveComparison
                )
            }

            // 25. Advisr Care
            composable(Screen.AdvisrCare.route) {
                AdvisrCareScreen(
                    messages = uiState.chatMessages,
                    onSendMessage = appViewModel::sendChatMessage
                )
            }

            // 26. Daily Habits
            composable(Screen.DailyHabits.route) {
                DailyHabitsScreen(
                    todayRecord = appViewModel.getTodayHabits(),
                    onBackClick = { navController.popBackStack() },
                    onSaveHabits = appViewModel::saveDailyHabits
                )
            }

            // 27. Morning Routine
            composable(Screen.MorningRoutine.route) {
                MorningRoutineScreen(
                    tasks = uiState.morningTasks,
                    onBackClick = { navController.popBackStack() },
                    onToggleTask = { appViewModel.toggleRoutineTask(it, isMorning = true) },
                    onCompleteRemaining = { appViewModel.completeRemainingRoutineTasks(isMorning = true) },
                    onSwitchToNightClick = {
                        navController.navigate(Screen.NightRoutine.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 28. Night Routine
            composable(Screen.NightRoutine.route) {
                NightRoutineScreen(
                    tasks = uiState.nightTasks,
                    onBackClick = { navController.popBackStack() },
                    onToggleTask = { appViewModel.toggleRoutineTask(it, isMorning = false) },
                    onCompleteRemaining = { appViewModel.completeRemainingRoutineTasks(isMorning = false) },
                    onSwitchToMorningClick = {
                        navController.navigate(Screen.MorningRoutine.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            // 29. Notifications
            composable(Screen.Notifications.route) {
                NotificationsScreen(
                    currentPrefs = uiState.notificationPrefs,
                    onBackClick = { navController.popBackStack() },
                    onSavePreferences = appViewModel::saveNotificationPreferences
                )
            }

            // 30. Profile & Settings
            composable(Screen.ProfileSettings.route) {
                ProfileSettingsScreen(
                    userProfile = uiState.userProfile,
                    onEditProfileClick = { navController.navigate(Screen.ProfileDetails.route) },
                    onPersonalInfoClick = { navController.navigate(Screen.BasicInformation.route) },
                    onSkinPreferencesClick = { navController.navigate(Screen.SkinTypeSelection.route) },
                    onDiaryPrivacyClick = { navController.navigate(Screen.DiaryPasswordProtection.route) },
                    onNotificationsClick = { navController.navigate(Screen.Notifications.route) },
                    onExportData = appViewModel::exportUserDataJson,
                    onLogOutConfirmed = {
                        appViewModel.logOut()
                        navController.navigate(Screen.Welcome.route) {
                            popUpTo(0) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
        }

        AnimatedVisibility(
            visible = showBottomBar,
            enter = fadeIn(tween(200)),
            exit = fadeOut(tween(160)),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            DermaRhythmBottomBar(
                currentRoute = when (currentRoute) {
                    Screen.MoodTrend.route, Screen.SkinTrend.route -> Screen.DayGlowGraph.route
                    else -> currentRoute
                },
                onNavigate = { item ->
                    navController.navigate(item.route) {
                        popUpTo(Screen.HomeDashboard.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}
