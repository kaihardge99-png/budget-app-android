// Room DAO interfaces

package com.budgetapp.data.local

import androidx.room.*
import com.budgetapp.data.models.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Int): User?

    @Query("DELETE FROM users WHERE id = :id")
    suspend fun deleteUser(id: Int)
}

@Dao
interface BankAccountDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBankAccount(account: BankAccount)

    @Query("SELECT * FROM bank_accounts WHERE userId = :userId")
    fun getBankAccountsByUser(userId: Int): Flow<List<BankAccount>>

    @Query("DELETE FROM bank_accounts WHERE id = :id")
    suspend fun deleteBankAccount(id: Int)
}

@Dao
interface TransactionDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: Transaction)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransactions(transactions: List<Transaction>)

    @Query("SELECT * FROM transactions WHERE bankAccountId = :accountId ORDER BY transactionDate DESC")
    fun getTransactionsByAccount(accountId: Int): Flow<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE isIncome = 1 ORDER BY transactionDate DESC")
    fun getIncomeTransactions(): Flow<List<Transaction>>

    @Query("DELETE FROM transactions WHERE bankAccountId = :accountId")
    suspend fun deleteAccountTransactions(accountId: Int)
}

@Dao
interface RecurringBillDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBill(bill: RecurringBill)

    @Query("SELECT * FROM recurring_bills WHERE userId = :userId AND status = 'ACTIVE'")
    fun getActiveBills(userId: Int): Flow<List<RecurringBill>>

    @Query("SELECT * FROM recurring_bills WHERE userId = :userId")
    fun getAllBills(userId: Int): Flow<List<RecurringBill>>

    @Update
    suspend fun updateBill(bill: RecurringBill)

    @Delete
    suspend fun deleteBill(bill: RecurringBill)
}

@Dao
interface SavingsGoalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoal(goal: SavingsGoal)

    @Query("SELECT * FROM savings_goals WHERE userId = :userId AND status = 'ACTIVE'")
    fun getActiveGoals(userId: Int): Flow<List<SavingsGoal>>

    @Query("SELECT * FROM savings_goals WHERE userId = :userId ORDER BY priority")
    fun getGoalsByPriority(userId: Int): Flow<List<SavingsGoal>>

    @Update
    suspend fun updateGoal(goal: SavingsGoal)

    @Delete
    suspend fun deleteGoal(goal: SavingsGoal)
}
