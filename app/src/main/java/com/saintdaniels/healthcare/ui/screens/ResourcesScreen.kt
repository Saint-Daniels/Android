package com.saintdaniels.healthcare.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saintdaniels.healthcare.ui.theme.*

data class ResourceDocument(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val color: androidx.compose.ui.graphics.Color
)

@Composable
fun ResourcesScreen(modifier: Modifier = Modifier) {
    val documents = listOf(
        ResourceDocument("Healthcare Rewards Program Guide", "Complete guide to understanding how private subsidies work", Icons.Default.Book, PrimaryGreen),
        ResourceDocument("Compound Interest Vault Guide", "Detailed explanation of how unused rewards grow", Icons.Default.Description, AccentGold),
        ResourceDocument("Pharmacy Network Directory", "Comprehensive list of participating pharmacies", Icons.Default.List, PrimaryGreen),
        ResourceDocument("Rewards Application Form", "Complete application form to enroll in the program", Icons.Default.Description, AccentGold),
        ResourceDocument("Privacy Policy", "Our commitment to protecting your privacy", Icons.Default.Lock, PrimaryGreen),
        ResourceDocument("Terms of Service", "Terms and conditions for using our services", Icons.Default.Description, AccentGold)
    )
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Resources & Documents",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(documents) { document ->
                ResourceDocumentCard(document = document)
            }
        }
    }
}

@Composable
fun ResourceDocumentCard(document: ResourceDocument) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = document.icon,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = document.color
            )
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = document.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = document.description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
            
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}

