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
import com.saintdaniels.healthcare.data.models.ApplicationFormData
import com.saintdaniels.healthcare.ui.theme.*

@Composable
fun ApplicationScreen(modifier: Modifier = Modifier) {
    var currentStep by remember { mutableStateOf(1) }
    var formData by remember { mutableStateOf(ApplicationFormData()) }
    var showSignaturePad by remember { mutableStateOf(false) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Progress indicator
        LinearProgressIndicator(
            progress = { currentStep / 6f },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
        
        Text(
            text = "Step $currentStep of 6",
            modifier = Modifier.padding(horizontal = 16.dp),
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Step content
        when (currentStep) {
            1 -> PersonalInfoStep(formData, { formData = it })
            2 -> FamilyInfoStep(formData, { formData = it })
            3 -> AddressStep(formData, { formData = it })
            4 -> InsuranceInfoStep(formData, { formData = it })
            5 -> ReviewStep(formData)
            6 -> SignatureStep(formData, { formData = it }, { showSignaturePad = true })
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Navigation buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (currentStep > 1) {
                OutlinedButton(
                    onClick = { currentStep-- },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Previous")
                }
            }
            
            Button(
                onClick = {
                    if (currentStep < 6) {
                        currentStep++
                    } else {
                        // Submit application
                    }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
            ) {
                Text(if (currentStep < 6) "Next" else "Submit")
            }
        }
    }
}

@Composable
fun PersonalInfoStep(formData: ApplicationFormData, onDataChange: (ApplicationFormData) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Personal Information", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        
        OutlinedTextField(
            value = formData.firstName,
            onValueChange = { onDataChange(formData.copy(firstName = it)) },
            label = { Text("First Name *") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = formData.lastName,
            onValueChange = { onDataChange(formData.copy(lastName = it)) },
            label = { Text("Last Name *") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = formData.email,
            onValueChange = { onDataChange(formData.copy(email = it)) },
            label = { Text("Email *") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = formData.phone,
            onValueChange = { onDataChange(formData.copy(phone = it)) },
            label = { Text("Phone") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun FamilyInfoStep(formData: ApplicationFormData, onDataChange: (ApplicationFormData) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Family Information", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        
        Switch(
            checked = formData.isMarried,
            onCheckedChange = { onDataChange(formData.copy(isMarried = it)) },
            label = { Text("Married") }
        )
        
        if (formData.isMarried) {
            OutlinedTextField(
                value = formData.spouseFirstName,
                onValueChange = { onDataChange(formData.copy(spouseFirstName = it)) },
                label = { Text("Spouse First Name") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun AddressStep(formData: ApplicationFormData, onDataChange: (ApplicationFormData) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Residential Address", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        
        OutlinedTextField(
            value = formData.streetAddress,
            onValueChange = { onDataChange(formData.copy(streetAddress = it)) },
            label = { Text("Street Address *") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = formData.city,
            onValueChange = { onDataChange(formData.copy(city = it)) },
            label = { Text("City *") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = formData.state,
            onValueChange = { onDataChange(formData.copy(state = it)) },
            label = { Text("State *") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = formData.zipCode,
            onValueChange = { onDataChange(formData.copy(zipCode = it)) },
            label = { Text("ZIP Code *") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun InsuranceInfoStep(formData: ApplicationFormData, onDataChange: (ApplicationFormData) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Insurance Information", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        
        Switch(
            checked = formData.hasExistingInsurance,
            onCheckedChange = { onDataChange(formData.copy(hasExistingInsurance = it)) },
            label = { Text("Has Existing Insurance") }
        )
        
        if (formData.hasExistingInsurance) {
            OutlinedTextField(
                value = formData.healthInsuranceProvider,
                onValueChange = { onDataChange(formData.copy(healthInsuranceProvider = it)) },
                label = { Text("Insurance Provider") },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun ReviewStep(formData: ApplicationFormData) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Review Your Information", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        
        Text("Name: ${formData.firstName} ${formData.lastName}")
        Text("Email: ${formData.email}")
        Text("Phone: ${formData.phone}")
        Text("Address: ${formData.streetAddress}, ${formData.city}, ${formData.state} ${formData.zipCode}")
    }
}

@Composable
fun SignatureStep(
    formData: ApplicationFormData,
    onDataChange: (ApplicationFormData) -> Unit,
    onShowSignaturePad: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Signature", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        
        Button(
            onClick = onShowSignaturePad,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
        ) {
            Icon(Icons.Default.Edit, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (formData.signatureData != null) "Signature Captured - Tap to Change" else "Sign Here")
        }
        
        Switch(
            checked = formData.signatureConsent,
            onCheckedChange = { onDataChange(formData.copy(signatureConsent = it)) },
            label = { Text("I consent to the terms and conditions") }
        )
    }
}

