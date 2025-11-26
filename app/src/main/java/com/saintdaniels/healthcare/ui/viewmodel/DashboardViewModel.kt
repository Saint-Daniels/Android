package com.saintdaniels.healthcare.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.saintdaniels.healthcare.data.models.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DashboardViewModel : ViewModel() {
    private val _balanceData = MutableStateFlow<BalanceData?>(null)
    val balanceData: StateFlow<BalanceData?> = _balanceData.asStateFlow()
    
    private val _adCampaigns = MutableStateFlow<List<AdCampaign>>(emptyList())
    val adCampaigns: StateFlow<List<AdCampaign>> = _adCampaigns.asStateFlow()
    
    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions: StateFlow<List<Transaction>> = _transactions.asStateFlow()
    
    private val _pharmacies = MutableStateFlow<List<Pharmacy>>(emptyList())
    val pharmacies: StateFlow<List<Pharmacy>> = _pharmacies.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    init {
        loadDashboardData()
    }
    
    private fun loadDashboardData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // Simulate API call
                kotlinx.coroutines.delay(1000)
                
                _balanceData.value = BalanceData(
                    subsidyBalance = 1247.50,
                    compoundInterest = 18.0,
                    monthlyEarnings = 89.25,
                    totalEarned = 2456.80,
                    totalSpent = 1209.30,
                    pharmacyCount = 3
                )
                
                _adCampaigns.value = listOf(
                    AdCampaign(1, "Health Brand A", "Cardiovascular Health Education", "Learn about heart health and earn rewards", 12.50, "2 hours ago", true, "Cardiovascular"),
                    AdCampaign(2, "Wellness Brand B", "Nutrition & Metabolism Insights", "Discover how nutrition affects your metabolism", 8.75, "1 day ago", true, "Nutrition"),
                    AdCampaign(3, "Pharma Brand C", "Mental Health Awareness Campaign", "Support mental health awareness", 15.00, "2 days ago", false, "Mental Health"),
                    AdCampaign(4, "Vitality Plus", "Exercise & Fitness Program", "Get active and earn rewards", 10.25, "3 days ago", false, "Fitness"),
                    AdCampaign(5, "Wellness Pro", "Sleep Health Initiative", "Improve your sleep quality", 7.50, "5 days ago", true, "Wellness")
                )
                
                _transactions.value = listOf(
                    Transaction(1, TransactionType.EARNED, 12.50, "Health Brand A Campaign", System.currentTimeMillis() - 7200000, null),
                    Transaction(2, TransactionType.SPENT, -45.30, "Prescription Purchase", System.currentTimeMillis() - 86400000, "CVS Pharmacy"),
                    Transaction(3, TransactionType.INTEREST, 2.15, "Daily Compound Interest", System.currentTimeMillis() - 172800000, null),
                    Transaction(4, TransactionType.EARNED, 8.75, "Wellness Brand B Campaign", System.currentTimeMillis() - 259200000, null),
                    Transaction(5, TransactionType.SPENT, -32.10, "Over-the-counter Medications", System.currentTimeMillis() - 345600000, "Walgreens"),
                    Transaction(6, TransactionType.INTEREST, 1.85, "Daily Compound Interest", System.currentTimeMillis() - 432000000, null)
                )
                
                _pharmacies.value = listOf(
                    Pharmacy(1, "CVS Pharmacy", "123 Main St", "Austin", "TX", "78701", "(512) 555-0100", 0.5, 30.2672, -97.7431),
                    Pharmacy(2, "Walgreens", "456 Oak Ave", "Austin", "TX", "78702", "(512) 555-0200", 1.2, 30.2747, -97.7403),
                    Pharmacy(3, "H-E-B Pharmacy", "789 Elm St", "Austin", "TX", "78703", "(512) 555-0300", 2.1, 30.2711, -97.7467),
                    Pharmacy(4, "Walmart Pharmacy", "321 Pine St", "Austin", "TX", "78704", "(512) 555-0400", 2.8, 30.2650, -97.7500),
                    Pharmacy(5, "Target Pharmacy", "654 Maple Ave", "Austin", "TX", "78705", "(512) 555-0500", 3.2, 30.2700, -97.7450)
                )
                
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Failed to load dashboard data: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun refresh() {
        loadDashboardData()
    }
    
    fun markAdAsRead(adId: Int) {
        _adCampaigns.value = _adCampaigns.value.map { ad ->
            if (ad.id == adId) ad.copy(read = true) else ad
        }
    }
}

