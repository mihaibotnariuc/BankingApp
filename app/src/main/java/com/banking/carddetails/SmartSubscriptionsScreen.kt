package com.banking.carddetails

import com.banking.carddetails.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SmartSubscriptionsScreen(
    onBack: () -> Unit,
    onSubscriptionClick: () -> Unit
) {
    val upcoming = listOf(
        SubscriptionItem("Amazon", "Monthly, next on 1 Dec", "70.00 MDL", Color(0xFF000000)),
        SubscriptionItem("Capcut", "Monthly, next on 1 Dec", "100.00 MDL", Color(0xFF000000))
    )
    val subs = listOf(
        SubscriptionItem("Youtube", "Monthly, next on 5 Dec", "100.00 MDL", Color(0xFFE50914)),
        SubscriptionItem("Netflix", "Monthly, next on 5 Dec", "129.00 MDL", Color(0xFF111111)),
        SubscriptionItem("Spotify", "Monthly, next on 5 Dec", "129.00 MDL", Color(0xFF1DB954)),
        SubscriptionItem("Amazon", "Monthly, next on 10 Dec", "70.00 MDL", Color(0xFF000000)),
        SubscriptionItem("Capcut", "Monthly, next on 10 Dec", "100.00 MDL", Color(0xFF000000)),
        SubscriptionItem("iCloud", "Monthly, next on 11 Dec", "260.00 MDL", Color(0xFF1E90FF)),
        SubscriptionItem("Canva Pro", "Monthly, next on 1 Dec", "179.00 MDL", Color(0xFF00C4CC))
    )

    val gradient = Brush.verticalGradient(
        listOf(Color(0xFFE6F0F7), Color(0xFFF6F7F9))
    )

    var query by remember { mutableStateOf("") }
    val filteredUpcoming = upcoming.filter { it.matches(query) }
    val filteredSubs = subs.filter { it.matches(query) }

    Column(
        Modifier
            .fillMaxSize()
            .background(gradient)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = "Back")
            }
            Spacer(Modifier.weight(1f))
            Text(
                text = "Subscription list",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.weight(1f))
            Spacer(Modifier.width(48.dp)) // Balance for back button
        }

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
            placeholder = { Text("Search subscription") },
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White, RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = Color(0xFF1EA59C),
                unfocusedBorderColor = Color(0xFFE0E6EA)
            )
        )

        Spacer(Modifier.height(18.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            tonalElevation = 2.dp
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                if (filteredUpcoming.isNotEmpty()) {
                    SectionHeader(title = "Upcoming", amount = "-170 MDL")
                    filteredUpcoming.forEach {
                        SubscriptionCard(
                            item = it,
                            onClick = onSubscriptionClick
                        )
                    }
                }

                if (filteredSubs.isNotEmpty()) {
                    if (filteredUpcoming.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                    }
                    SectionHeader(title = "Other subscriptions", amount = "-397 MDL")
                    filteredSubs.forEach {
                        SubscriptionCard(
                            item = it,
                            onClick = onSubscriptionClick
                        )
                    }
                }
            }
        }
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
    item: SubscriptionItem,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
            val logoResId = item.getLogoResourceId()
            if (logoResId != null) {
                Image(
                    painter = painterResource(id = logoResId),
                    contentDescription = "${item.name} logo",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(item.color),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.logoLetter,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(item.name, fontWeight = FontWeight.SemiBold)
            Text(item.detail, color = Color(0xFF6B7478), fontSize = 12.sp)
        }
        Text(item.amount, fontWeight = FontWeight.SemiBold)
    }
}

private data class SubscriptionItem(
    val name: String,
    val detail: String,
    val amount: String,
    val color: Color
) {
    val logoLetter: String = name.firstOrNull()?.toString().orEmpty().uppercase()
    
    fun getLogoResourceId(): Int? {
        return when (name.lowercase()) {
            "youtube" -> R.drawable.youtube_logo
            "netflix" -> R.drawable.netflix
            "spotify" -> R.drawable.spotify
            "amazon" -> R.drawable.amazon
            "capcut" -> R.drawable.cupcut
            "icloud" -> R.drawable.icloud
            else -> null
        }
    }
}

private fun SubscriptionItem.matches(query: String): Boolean {
    if (query.isBlank()) return true
    return name.contains(query, ignoreCase = true)
}

