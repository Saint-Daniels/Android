package com.saintdaniels.healthcare.data

import com.saintdaniels.healthcare.data.models.*
import retrofit2.http.*

interface APIService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse
    
    @GET("dashboard/balance")
    suspend fun fetchBalanceData(): BalanceData
    
    @GET("dashboard/ads")
    suspend fun fetchAdCampaigns(): List<AdCampaign>
    
    @GET("dashboard/transactions")
    suspend fun fetchTransactions(): List<Transaction>
    
    @GET("pharmacies")
    suspend fun fetchPharmacies(
        @Query("lat") latitude: Double,
        @Query("lng") longitude: Double
    ): List<Pharmacy>
    
    @POST("submit-application")
    suspend fun submitApplication(@Body application: ApplicationFormData): ApplicationResponse
}

data class LoginRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    val token: String,
    val user: User
)

data class User(
    val email: String,
    val name: String?
)

data class ApplicationResponse(
    val success: Boolean,
    val message: String,
    val applicationId: String?
)

