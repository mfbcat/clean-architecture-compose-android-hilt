package com.artech.presentation.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.artech.domain.InsurancePolicy
import com.artech.domain.PolicyFrequency
import com.artech.domain.PolicyStatus
import java.time.LocalDate
import java.util.Date

@Composable
fun PolicyCard(policy: InsurancePolicy) {
    var expanded: Boolean by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = policy.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = Icons.Filled.ArrowDropDown,
                        contentDescription = "Read More",
                        modifier = Modifier.rotate(if (expanded) 180f else 0f)
                    )
                }
            }

            DetailRow(label = "Policy Number:", value = policy.number.toString())
            DetailRow(label = "Policy Status:", value = policy.status.toString())
            DetailRow(label = "Next Premium Due:", value = policy.nextPremiumDue.toString())

            if (!expanded) {
                Row(modifier = Modifier
                    .padding(top = 5.dp)
                    .fillMaxWidth(),
                    horizontalArrangement = Arrangement.End) {
                    Button(onClick = { expanded = !expanded }) {
                        Text(
                            text = "Read more",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                }
            }

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn(animationSpec = tween(300)),
                exit = fadeOut(animationSpec = tween(300))
            ) {
                Column(modifier = Modifier.padding()) {
                    DetailRow(label = "Start Date", value = policy.startDate.toString())
                    DetailRow(label = "Maturity Date", value = policy.maturityDate.toString())
                    DetailRow(label = "Sum Assured", value = policy.sumAssured.toString())
                    DetailRow(label = "Premium Frequency", value = policy.premiumFrequency.toString())
                    DetailRow(label = "Last Premium Paid", value = policy.lastPremiumPaid.toString())
                    DetailRow(label = "Next Premium Amount", value = policy.nextPremiumAmount.toString())
                }
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = "$label:", fontWeight = FontWeight.Medium)
        Text(text = value)
    }
}

//@Preview(showBackground = true)
@Composable
fun PreviewPolicyCard() {
    val samplePolicy = InsurancePolicy(
        id = 1,
        name = "Term Life Insurance",
        number =  123456789,
        status = PolicyStatus.ACTIVE,
        nextPremiumDue = LocalDate.of(2024, 2,1),
        startDate = LocalDate.of(2024, 2,1),
        maturityDate = LocalDate.of(2024, 2,1),
        sumAssured = 500_000,
        premiumFrequency = PolicyFrequency.YEARLY,
        lastPremiumPaid = 1_000,
        nextPremiumAmount = 250
    )
    PolicyCard(policy = samplePolicy)
}