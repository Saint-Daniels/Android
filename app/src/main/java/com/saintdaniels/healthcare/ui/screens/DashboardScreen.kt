package com.saintdaniels.healthcare.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saintdaniels.healthcare.data.models.*
import com.saintdaniels.healthcare.ui.theme.*

@Composable
fun DashboardScreen(modifier: Modifier = Modifier) {
    var selectedTab by remember { mutableStateOf(0) }
    val balanceData = remember {
        BalanceData(
            subsidyBalance = 1247.50,
            compoundInterest = 18.0,
            monthlyEarnings = 89.25,
            totalEarned = 2456.80,
            totalSpent = 1209.30,
            pharmacyCount = 3
        )
    }
    
    Column(modifier = modifier.fillMaxSize()) {
        // Tab selector
        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Balance") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Mailbox") }
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = { Text("Pharmacies") }
            )
            Tab(
                selected = selectedTab == 3,
                onClick = { selectedTab = 3 },
                text = { Text("History") }
            )
        }
        
        // Tab content
        when (selectedTab) {
            0 -> BalanceTab(balanceData)
            1 -> MailboxTab()
            2 -> PharmacyNetworkTab()
            3 -> TransactionHistoryTab()
        }
    }
}

@Composable
fun BalanceTab(balanceData: BalanceData) {
    var chartPeriod by remember { mutableStateOf("1W") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Balance card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(15.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Private Subsidy Balance",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "$${String.format("%.2f", balanceData.subsidyBalance)}",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryGreen
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Monthly Earnings",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                        Text(
                            text = "$${String.format("%.2f", balanceData.monthlyEarnings)}",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Compound Interest",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                        Text(
                            text = "${String.format("%.1f", balanceData.compoundInterest)}%",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
        
        // Chart period selector
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("1D", "1W", "1M", "3M", "1Y", "5Y").forEach { period ->
                FilterChip(
                    selected = chartPeriod == period,
                    onClick = { chartPeriod = period },
                    label = { Text(period) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        // Stats cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatCard(
                title = "Total Earned",
                value = "$${String.format("%.2f", balanceData.totalEarned)}",
                icon = Icons.Default.ArrowUpward,
                color = MaterialTheme.colorScheme.primary
            )
            StatCard(
                title = "Total Spent",
                value = "$${String.format("%.2f", balanceData.totalSpent)}",
                icon = Icons.Default.ArrowDownward,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
fun StatCard(title: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: androidx.compose.ui.graphics.Color) {
    Card(
        modifier = Modifier.weight(1f),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = title,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun MailboxTab() {
    val ads = remember {
        listOf(
            AdCampaign(1, "Health Brand A", "Cardiovascular Health Education", "Learn about heart health", 12.50, "2 hours ago", true, "Cardiovascular"),
            AdCampaign(2, "Wellness Brand B", "Nutrition & Metabolism", "Discover nutrition insights", 8.75, "1 day ago", true, "Nutrition"),
            AdCampaign(3, "Pharma Brand C", "Mental Health Awareness", "Support mental health", 15.00, "2 days ago", false, "Mental Health")
        )
    }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(ads.size) { index ->
            AdCampaignItem(ad = ads[index])
        }
    }
}

@Composable
fun AdCampaignItem(ad: AdCampaign) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (ad.read) SurfaceWhite else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row {
                if (!ad.read) {
                    Icon(
                        imageVector = Icons.Default.Circle,
                        contentDescription = "Unread",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(8.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(
                    text = ad.brand,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = ad.subject,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = ad.preview,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "+$${String.format("%.2f", ad.earnings)}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = ad.date,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Composable
fun PharmacyNetworkTab() {
    val pharmacies = remember {
        listOf(
            Pharmacy(1, "CVS Pharmacy", "123 Main St", "Austin", "TX", "78701", "(512) 555-0100", 0.5, 30.2672, -97.7431),
            Pharmacy(2, "Walgreens", "456 Oak Ave", "Austin", "TX", "78702", "(512) 555-0200", 1.2, 30.2747, -97.7403),
            Pharmacy(3, "H-E-B Pharmacy", "789 Elm St", "Austin", "TX", "78703", "(512) 555-0300", 2.1, 30.2711, -97.7467)
        )
    }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(pharmacies.size) { index ->
            PharmacyItem(pharmacy = pharmacies[index])
        }
    }
}

@Composable
fun PharmacyItem(pharmacy: Pharmacy) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = pharmacy.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                pharmacy.distance?.let {
                    Text(
                        text = "${String.format("%.1f", it)} mi",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${pharmacy.address}, ${pharmacy.city}, ${pharmacy.state} ${pharmacy.zipCode}",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Text(
                text = pharmacy.phone,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun TransactionHistoryTab() {
    val transactions = remember {
        listOf(
            Transaction(1, TransactionType.EARNED, 12.50, "Health Brand A Campaign", System.currentTimeMillis() - 7200000, null),
            Transaction(2, TransactionType.SPENT, -45.30, "Prescription Purchase", System.currentTimeMillis() - 86400000, "CVS Pharmacy"),
            Transaction(3, TransactionType.INTEREST, 2.15, "Daily Compound Interest", System.currentTimeMillis() - 172800000, null)
        )
    }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(transactions.size) { index ->
            TransactionItem(transaction = transactions[index])
        }
    }
}

@Composable
fun TransactionItem(transaction: Transaction) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = when (transaction.type) {
                    TransactionType.EARNED -> Icons.Default.ArrowDownward
                    TransactionType.SPENT -> Icons.Default.ArrowUpward
                    TransactionType.INTEREST -> Icons.Default.Percent
                },
                contentDescription = null,
                tint = when (transaction.type) {
                    TransactionType.EARNED, TransactionType.INTEREST -> MaterialTheme.colorScheme.primary
                    TransactionType.SPENT -> MaterialTheme.colorScheme.error
                },
                modifier = Modifier.size(40.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaction.description,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                transaction.pharmacy?.let {
                    Text(
                        text = it,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
                Text(
                    text = java.text.SimpleDateFormat("MMM dd, yyyy", java.util.Locale.getDefault()).format(java.util.Date(transaction.date)),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
            Text(
                text = "${if (transaction.amount >= 0) "+" else ""}$${String.format("%.2f", transaction.amount)}",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = when (transaction.type) {
                    TransactionType.EARNED, TransactionType.INTEREST -> MaterialTheme.colorScheme.primary
                    TransactionType.SPENT -> MaterialTheme.colorScheme.error
                }
            )
        }
    }
}

