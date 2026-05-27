// Data models for the app

package com.budgetapp.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

// User data
@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: Int,
    val email: String,
    val firstName: String? = null,
    val lastName: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

// Bank account linked via CDR
@Entity(tableName = "bank_accounts")
data class BankAccount(
    @PrimaryKey val id: Int,
    val userId: Int,
    val accountId: String,
    val accountName: String,
    val accountType: String,
    val balance: Double,
    val currency: String = "AUD",
    val lastSynced: Long? = null
)

// Transaction from CDR API
@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey val id: Int,
    val bankAccountId: Int,
    val description: String,
    val amount: Double,
    val transactionDate: LocalDate,
    val type: String, // DEBIT, CREDIT
    val merchantName: String? = null,
    val category: String? = null,
    val isIncome: Boolean = false
)

// Recurring bill (auto-detected or manual)
@Entity(tableName = "recurring_bills")
data class RecurringBill(
    @PrimaryKey val id: Int,
    val userId: Int,
    val name: String,
    val amount: Double,
    val frequency: String, // WEEKLY, FORTNIGHTLY, MONTHLY, YEARLY
    val dayOfCycle: Int? = null,
    val category: String? = null,
    val status: String = "ACTIVE",
    val nextOccurrence: LocalDate? = null
)

// Manual recurring expense
@Entity(tableName = "recurring_expenses")
data class RecurringExpense(
    @PrimaryKey val id: Int,
    val userId: Int,
    val name: String,
    val amount: Double,
    val frequency: String,
    val dayOfCycle: Int? = null,
    val category: String? = null,
    val status: String = "ACTIVE"
)

// One-off expense
@Entity(tableName = "one_off_expenses")
data class OneOffExpense(
    @PrimaryKey val id: Int,
    val userId: Int,
    val name: String,
    val amount: Double,
    val expenseDate: LocalDate,
    val category: String? = null,
    val notes: String? = null
)

// Income source
@Entity(tableName = "income_sources")
data class IncomeSource(
    @PrimaryKey val id: Int,
    val userId: Int,
    val name: String,
    val amount: Double,
    val frequency: String,
    val dayOfCycle: Int? = null,
    val status: String = "ACTIVE"
)

// Savings goal
@Entity(tableName = "savings_goals")
data class SavingsGoal(
    @PrimaryKey val id: Int,
    val userId: Int,
    val name: String,
    val targetAmount: Double,
    val currentAmount: Double = 0.0,
    val priority: Int = 1,
    val deadline: LocalDate? = null,
    val category: String? = null,
    val status: String = "ACTIVE"
)

// Budget calculation result
data class BudgetCalculation(
    val weeklyIncome: Double,
    val weeklyBills: Double,
    val weeklyExpenses: Double,
    val availableSavings: Double,
    val savingsGoals: List<SavingsGoal>,
    val recommendedAllocation: Map<Int, Double> // goalId to amount
)

// API Response wrapper
data class ApiResponse<T>(
    val data: T? = null,
    val error: String? = null,
    val success: Boolean
)
