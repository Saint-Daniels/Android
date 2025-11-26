package com.saintdaniels.healthcare.data.models

data class BalanceData(
    val subsidyBalance: Double,
    val compoundInterest: Double,
    val monthlyEarnings: Double,
    val totalEarned: Double,
    val totalSpent: Double,
    val pharmacyCount: Int
)

data class BalanceHistoryPoint(
    val time: Int,
    val balance: Double
)

data class AdCampaign(
    val id: Int,
    val brand: String,
    val subject: String,
    val preview: String,
    val earnings: Double,
    val date: String,
    val read: Boolean,
    val category: String
)

data class Transaction(
    val id: Int,
    val type: TransactionType,
    val amount: Double,
    val description: String,
    val date: Long,
    val pharmacy: String?
)

enum class TransactionType {
    EARNED,
    SPENT,
    INTEREST
}

data class Pharmacy(
    val id: Int,
    val name: String,
    val address: String,
    val city: String,
    val state: String,
    val zipCode: String,
    val phone: String,
    val distance: Double?,
    val latitude: Double,
    val longitude: Double
)

