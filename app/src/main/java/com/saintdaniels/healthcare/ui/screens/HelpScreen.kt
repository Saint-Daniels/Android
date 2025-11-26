package com.saintdaniels.healthcare.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.saintdaniels.healthcare.ui.theme.*

data class FAQItem(
    val question: String,
    val answer: String
)

@Composable
fun HelpScreen(modifier: Modifier = Modifier) {
    val faqs = remember {
        listOf(
            FAQItem(
                "How do I earn rewards?",
                "You earn rewards by engaging with health brand campaigns in your mailbox. Each campaign you view and interact with adds to your private subsidy balance."
            ),
            FAQItem(
                "How do I spend rewards?",
                "You can spend rewards at any participating pharmacy in our network. Simply use your virtual card at checkout, or show the pharmacy your account QR code."
            ),
            FAQItem(
                "How does compound interest work?",
                "Unused rewards in your account grow daily through our compound interest system. The longer you keep rewards in your account, the more they grow."
            ),
            FAQItem(
                "What is a private subsidy?",
                "A private subsidy is your earned healthcare reward balance that you can use at participating pharmacies. It's separate from insurance and works like a healthcare savings account."
            ),
            FAQItem(
                "How do I find nearby pharmacies?",
                "Use the Pharmacy Network tab in your dashboard. The app will use your location to show the nearest participating pharmacies, or you can search by city or address."
            ),
            FAQItem(
                "Is my information secure?",
                "Yes, we use enterprise-grade encryption and security measures to protect your personal and financial information. Your data is never shared with third parties without your consent."
            ),
            FAQItem(
                "Can I transfer my balance?",
                "Your balance is tied to your account and cannot be transferred to another account. However, you can use your virtual card to make purchases at any participating pharmacy."
            ),
            FAQItem(
                "What if I have a problem with a transaction?",
                "Contact our support team through the app or email support@saintdaniels.com. We'll investigate and resolve any issues within 2-3 business days."
            )
        )
    }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Help Center",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PrimaryGreen,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Text(
            text = "Frequently Asked Questions",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(faqs) { faq ->
                ExpandableFAQItem(faq = faq)
            }
        }
    }
}

@Composable
fun ExpandableFAQItem(faq: FAQItem) {
    var expanded by remember { mutableStateOf(false) }
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = { expanded = !expanded }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = faq.question,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = PrimaryGreen
                )
            }
            
            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column {
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = faq.answer,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}

