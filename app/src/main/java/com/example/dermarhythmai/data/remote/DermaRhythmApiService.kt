package com.example.dermarhythmai.data.remote

import com.example.dermarhythmai.data.model.ChatMessage
import com.example.dermarhythmai.data.model.SkinAnalysisResult
import com.example.dermarhythmai.data.model.UserProfile

/**
 * Future Python REST API service contract (e.g., FastAPI / Flask + Retrofit).
 *
 * No real API keys, tokens, or network endpoints are hardcoded here.
 * During frontend development, [DermaRhythmRepository] serves clearly labelled
 * sample data so the app runs cleanly offline without a backend.
 */
interface DermaRhythmApiService {
    suspend fun fetchUserProfile(userId: String): Result<UserProfile>
    suspend fun submitSkinCheckImage(imageReference: String): Result<SkinAnalysisResult>
    suspend fun fetchAnalysisHistory(userId: String): Result<List<SkinAnalysisResult>>
    suspend fun askAdvisrCare(prompt: String, recentHistorySummary: String): Result<ChatMessage>
}

class SampleDermaRhythmApiService : DermaRhythmApiService {
    override suspend fun fetchUserProfile(userId: String): Result<UserProfile> =
        Result.failure(UnsupportedOperationException("Python REST API not connected yet (using sample data)."))

    override suspend fun submitSkinCheckImage(imageReference: String): Result<SkinAnalysisResult> =
        Result.failure(UnsupportedOperationException("AI facial analysis backend not connected yet (using sample data)."))

    override suspend fun fetchAnalysisHistory(userId: String): Result<List<SkinAnalysisResult>> =
        Result.failure(UnsupportedOperationException("History API not connected yet (using sample data)."))

    override suspend fun askAdvisrCare(prompt: String, recentHistorySummary: String): Result<ChatMessage> =
        Result.failure(UnsupportedOperationException("Advisr Care AI backend not connected yet (using sample data)."))
}
