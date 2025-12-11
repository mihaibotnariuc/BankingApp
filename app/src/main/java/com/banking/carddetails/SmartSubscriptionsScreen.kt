package com.banking.carddetails

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SmartSubscriptionsScreen(
    onBack: () -> Unit,
    onSubscriptionClick: () -> Unit
) {
    val gradient = Brush.verticalGradient(
        listOf(Color(0xFFE6F0F7), Color(0xFFF6F7F9))
    )

    Column(
        Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = "Back")
            }
            Spacer(Modifier.width(6.dp))
            Text(
                text = "Subscription list",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.Outlined.ChevronRight, contentDescription = null, tint = Color.Transparent)
        }

        Spacer(Modifier.height(12.dp))

        var query by remember { mutableStateOf("") }
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
            placeholder = { Text("Search subscription") },
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF1EA59C),
                unfocusedBorderColor = Color(0xFFE0E6EA)
            )
        )

        Spacer(Modifier.height(18.dp))

        SectionHeader(title = "Upcoming", amount = "-170 MDL")
        SubscriptionCard(
            name = "Amazon",
            detail = "Monthly, next on 1 Dec",
            amount = "70.00 MDL",
            onClick = onSubscriptionClick
        )
        SubscriptionCard(
            name = "Capcut",
            detail = "Monthly, next on 1 Dec",
            amount = "100.00 MDL",
            onClick = onSubscriptionClick
        )

        Spacer(Modifier.height(14.dp))

        SectionHeader(title = "Subs", amount = "-397 MDL")
        SubscriptionCard(
            name = "Youtube",
            detail = "Monthly, next on 5 Dec",
            amount = "100.00 MDL",
            onClick = onSubscriptionClick
        )
        SubscriptionCard(
            name = "Netflix",
            detail = "Monthly, next on 5 Dec",
            amount = "129.00 MDL",
            onClick = onSubscriptionClick
        )
        SubscriptionCard(
            name = "Spotify",
            detail = "Monthly, next on 5 Dec",
            amount = "129.00 MDL",
            onClick = onSubscriptionClick
        )
        SubscriptionCard(
            name = "Amazon",
            detail = "Monthly, next on 10 Dec",
            amount = "70.00 MDL",
            onClick = onSubscriptionClick
        )
        SubscriptionCard(
            name = "Capcut",
            detail = "Monthly, next on 10 Dec",
            amount = "100.00 MDL",
            onClick = onSubscriptionClick
        )
        SubscriptionCard(
            name = "iCloud",
            detail = "Monthly, next on 11 Dec",
            amount = "260.00 MDL",
            onClick = onSubscriptionClick
        )
        SubscriptionCard(
            name = "Canva Pro",
            detail = "Monthly, next on 1 Dec",
            amount = "179.00 MDL",
            onClick = onSubscriptionClick
        )
    }
}

@Composable
private fun SectionHeader(title: String, amount: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontWeight = FontWeight.SemiBold, color = Color(0xFF4F5A60))
        Spacer(Modifier.weight(1f))
        Text(amount, color = Color(0xFF95A1AA), fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun SubscriptionCard(
    name: String,
    detail: String,
    amount: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        color = Color.White,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFEFF2F4))
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontWeight = FontWeight.SemiBold)
                Text(detail, color = Color(0xFF6B7478), fontSize = 12.sp)
            }
            Text(amount, fontWeight = FontWeight.SemiBold)
        }
    }
}
