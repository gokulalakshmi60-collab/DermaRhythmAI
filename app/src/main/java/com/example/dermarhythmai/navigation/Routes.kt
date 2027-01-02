package com.example.dermarhythmai.navigation

/**
 * Strongly typed navigation routes for all 30 screens in DermaRhythm AI.
 */
sealed class Screen(
    val route: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    val stageLabel: String
) {
    // 1–2: Launch
    data object Splash : Screen("splash", 1, "Splash Screen", "D logo, princess & cat illustration, animated loading bar", "Stage 1 • Ready")
    data object Welcome : Screen("welcome", 2, "Welcome", "Get Started & Login entry screen", "Stage 1 • Ready")

    // 3–5: Onboarding
    data object OnboardingSkinAnalysis : Screen("onboarding_one", 3, "AI Facial Skin Analysis", "Understand hydration, clarity & tone patterns gently", "Stage 2 • Onboarding")
    data object OnboardingProgressTracking : Screen("onboarding_two", 4, "Skin Progress Tracking", "Visualise daily improvements with soft charts", "Stage 2 • Onboarding")
    data object OnboardingPersonalDiary : Screen("onboarding_three", 5, "Personal Skin Diary", "Private reflections paired with mood tracking", "Stage 2 • Onboarding")

    // 6–8: Authentication
    data object Login : Screen("login", 6, "Login", "Sign in to continue your skin rhythm", "Stage 2 • Auth")
    data object CreateAccount : Screen("create_account", 7, "Create Account", "Set up your personal profile safely", "Stage 2 • Auth")
    data object ForgotPassword : Screen("forgot_password", 8, "Forgot Password", "Demo password reset request flow", "Stage 2 • Auth")

    // 9–11: Profile Setup
    data object ProfileDetails : Screen("profile_details", 9, "Profile Details", "Name, contact & personal introduction", "Stage 3 • Profile Setup")
    data object BasicInformation : Screen("basic_information", 10, "Basic Information", "Age, lifestyle & environment context", "Stage 3 • Profile Setup")
    data object SkinTypeSelection : Screen("skin_type_selection", 11, "Skin Type Selection", "Choose Normal, Dry, Oily, Combination or Sensitive", "Stage 3 • Profile Setup")

    // 12: Core Hub
    data object HomeDashboard : Screen("home", 12, "Home Dashboard", "6 feature cards, daily check-in & quick access", "Stage 3 • Dashboard")

    // 13–14: Skin Analysis
    data object StartSkinCheck : Screen("start_skin_check", 13, "Start Skin Check", "Camera & gallery selection for facial tracking", "Stage 4 • Skin Check")
    data object SkinAnalysisResult : Screen("skin_analysis_result", 14, "AI Skin Analysis Result", "Sample educational glow, hydration & clarity breakdown", "Stage 4 • Skin Check")

    // 15–17: Diary
    data object DailySkinDiary : Screen("daily_skin_diary", 15, "Daily Skin Diary", "Personal entries & private reflection log", "Stage 4 • Diary")
    data object DiaryPasswordProtection : Screen("diary_password_protection", 16, "Diary Lock", "Salted SHA-256 PIN protection for private notes", "Stage 4 • Diary")
    data object WriteDiary : Screen("write_diary", 17, "Write Diary", "Add your daily skin notes and observations", "Stage 4 • Diary")

    // 18–19: Mood
    data object DayMoodCalendar : Screen("day_mood_calendar", 18, "DayMood Calendar", "Selectable calendar showing daily mood tags", "Stage 5 • Mood")
    data object TodaysMood : Screen("todays_mood", 19, "Today's Mood", "Record and save how you feel today", "Stage 5 • Mood")

    // 20–23: Trends & Analytics
    data object DayGlowGraph : Screen("day_glow_graph", 20, "DayGlow Graph", "Overview chart of your sample skin rhythm", "Stage 5 • Trends")
    data object MoodTrend : Screen("mood_trend", 21, "Mood Trend", "Sample emotional wellness pattern over time", "Stage 5 • Trends")
    data object SkinTrend : Screen("skin_trend", 22, "Skin Trend", "Sample glow & hydration progress over 10 days", "Stage 5 • Trends")
    data object SkinMoodCorrelation : Screen("skin_mood_correlation", 23, "Skin & Mood Correlation", "Explore how calm days align with skin comfort", "Stage 5 • Trends")

    // 24–25: Comparison & AI Consultation
    data object GoCompare : Screen("go_compare", 24, "GoCompare", "Side-by-side Day 1 vs Day 10 progress view", "Stage 6 • Compare & Care")
    data object AdvisrCare : Screen("advisr_care", 25, "Advisr Care", "Educational AI skincare chat consultation", "Stage 6 • Compare & Care")

    // 26–28: Habits & Routines
    data object DailyHabits : Screen("daily_habits", 26, "Daily Habits", "Track sleep, water intake, diet & stress", "Stage 6 • Habits & Routines")
    data object MorningRoutine : Screen("morning_routine", 27, "Morning Routine", "Interactive AM skincare checklist & cat buddy", "Stage 6 • Habits & Routines")
    data object NightRoutine : Screen("night_routine", 28, "Night Routine", "Interactive PM skincare checklist & cat buddy", "Stage 6 • Habits & Routines")

    // 29–30: Notifications & Settings
    data object Notifications : Screen("notifications", 29, "Notifications", "Gentle reminders for routines & check-ins", "Stage 7 • Settings")
    data object ProfileSettings : Screen("profile_settings", 30, "Profile & Settings", "Manage profile, skin type, privacy & notices", "Stage 7 • Settings")

    companion object {
        val allScreens: List<Screen> = listOf(
            Splash, Welcome,
            OnboardingSkinAnalysis, OnboardingProgressTracking, OnboardingPersonalDiary,
            Login, CreateAccount, ForgotPassword,
            ProfileDetails, BasicInformation, SkinTypeSelection,
            HomeDashboard,
            StartSkinCheck, SkinAnalysisResult,
            DailySkinDiary, DiaryPasswordProtection, WriteDiary,
            DayMoodCalendar, TodaysMood,
            DayGlowGraph, MoodTrend, SkinTrend, SkinMoodCorrelation,
            GoCompare, AdvisrCare,
            DailyHabits, MorningRoutine, NightRoutine,
            Notifications, ProfileSettings
        )

        val bottomBarRoutes: Set<String> = setOf(
            DailySkinDiary.route,
            DayGlowGraph.route,
            MoodTrend.route,
            SkinTrend.route,
            AdvisrCare.route,
            ProfileSettings.route
        )
    }
}
