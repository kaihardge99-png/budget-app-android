// Retrofit API interface for backend communication

package com.budgetapp.data.remote

import com.budgetapp.data.models.ApiResponse
import com.budgetapp.data.models.BankAccount
import com.budgetapp.data.models.Transaction
import retrofit2.http.*

interface BudgetApiService {
    
    // Authentication endpoints
    @POST("/auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): ApiResponse<LoginResponse>

    @POST("/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): ApiResponse<LoginResponse>

    @GET("/auth/cdr/authorize")
    suspend fun getCDRAuthUrl(): ApiResponse<CDRAuthResponse>

    @POST("/auth/cdr/callback")
    suspend fun cdnCallback(
        @Body request: CDRCallbackRequest
    ): ApiResponse<String>

    // Bank accounts endpoints
    @GET("/accounts")
    suspend fun getBankAccounts(
        @Header("Authorization") token: String
    ): ApiResponse<List<BankAccount>>

    @POST("/accounts/sync")
    suspend fun syncTransactions(
        @Header("Authorization") token: String,
        @Body request: SyncRequest
    ): ApiResponse<List<Transaction>>

    // Budget & calculations
    @GET("/budget/calculation")
    suspend fun calculateBudget(
        @Header("Authorization") token: String
    ): ApiResponse<BudgetCalculationResponse>
}

// Request/Response DTOs
data class RegisterRequest(
    val email: String,
    val password: String,
    val firstName: String? = null,
    val lastName: String? = null
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val user: UserResponse,
    val token: String
)

data class UserResponse(
    val id: Int,
    val email: String
)

data class CDRAuthResponse(
    val authUrl: String,
    val state: String,
    val nonce: String
)

data class CDRCallbackRequest(
    val code: String,
    val userId: Int
)

data class SyncRequest(
    val accountId: String
)

data class BudgetCalculationResponse(
    val weeklyIncome: Double,
    val weeklyBills: Double,
    val weeklyExpenses: Double,
    val availableSavings: Double
)
