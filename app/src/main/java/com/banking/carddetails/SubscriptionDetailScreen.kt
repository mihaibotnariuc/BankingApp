package com.banking.carddetails

import android.annotation.SuppressLint
import android.webkit.WebView
import android.webkit.WebViewClient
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Block
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.banking.carddetails.R

@Composable
fun SubscriptionDetailScreen(
    onBack: () -> Unit,
    onManage: () -> Unit,
    onViewReceipt: () -> Unit
) {
    val lightBackground = Color(0xFFE6F0F7)

    Column(modifier = Modifier.fillMaxSize()) {
        // Dark gray header section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF2E2E2E))
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Outlined.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    Spacer(Modifier.weight(1f))
                    Text(
                        text = "Details",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    Spacer(Modifier.weight(1f))
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    "05.12.2025 • 11:42 | Processing",
                    color = Color(0xFFB0B0B0),
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    "129.00 MDL",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "Balance after transaction: 9 734.73 MDL",
                    color = Color(0xFFB0B0B0),
                    fontSize = 14.sp
                )
            }
        }

        // Main content area with white cards
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(lightBackground)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            // Main transaction details card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                tonalElevation = 2.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Spotify logo and name
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.spotify_copy),
                            contentDescription = "Spotify logo",
                            modifier = Modifier.size(40.dp),
                            contentScale = ContentScale.Fit
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            "Spotify",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF1DB954)
                        )
                    }

                    Spacer(Modifier.height(16.dp))

                    // Transaction details
                    DetailRow("Source", "gama universal • 4345")
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Amount", color = Color(0xFF6B7478))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "129.00 MDL",
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF2E414D)
                            )
                            Spacer(Modifier.width(6.dp))
                            Icon(
                                Icons.Outlined.Info,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                                tint = Color(0xFF9E9E9E)
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    DetailRow("RRN", "21834728493232")
                    Spacer(Modifier.height(12.dp))
                    DetailRow("APPC", "846253")
                    Spacer(Modifier.height(12.dp))
                    DetailRow("Additional information", "Chişinău")

                    Spacer(Modifier.height(16.dp))

                    // History section
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "History",
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF4F5A60)
                        )
                        Text(
                            "-387 MDL",
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF4F5A60)
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    // History entries
                    HistoryRowWithLogo("Spotify", "05.11.2025", "129.00 MDL")
                    HistoryRowWithLogo("Spotify", "05.10.2025", "129.00 MDL")
                    HistoryRowWithLogo("Spotify", "05.09.2025", "129.00 MDL")

                    Spacer(Modifier.height(16.dp))

                    // Manage subscription button
                    Image(
                        painter = painterResource(id = R.drawable.manage_subscription_btn),
                        contentDescription = "Manage subscription",
                        modifier = Modifier
                            .width(223.dp)
                            .height(48.dp)
                            .clickable { onManage() },
                        contentScale = ContentScale.FillBounds
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Receipt card
            Image(
                painter = painterResource(id = R.drawable.receipt_image),
                contentDescription = "Receipt",
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onViewReceipt() },
                contentScale = ContentScale.FillWidth
            )

        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Color(0xFF6B7478))
        Text(value, fontWeight = FontWeight.SemiBold, color = Color(0xFF2E414D))
    }
}

@Composable
private fun HistoryRowWithLogo(title: String, date: String, amount: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.spotify_copy),
            contentDescription = "Spotify logo",
            modifier = Modifier.size(32.dp),
            contentScale = ContentScale.Fit
        )
        Spacer(Modifier.width(12.dp))
        Text(title, modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
        Column(horizontalAlignment = Alignment.End) {
            Text(date, color = Color(0xFF6B7478), fontSize = 13.sp)
            Text(amount, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        }
    }
}

@Composable
fun LoadingScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F8))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = "Back")
            }
            Spacer(Modifier.weight(1f))
            Text("Title")
            Spacer(Modifier.weight(1f))
            Icon(Icons.Outlined.ChevronRight, contentDescription = null, tint = Color.Transparent)
        }

        Spacer(Modifier.height(80.dp))

        CircularProgressIndicator(color = Color(0xFF1EA59C), strokeWidth = 6.dp)
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(onBack: () -> Unit, url: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F8))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = "Back")
            }
            Spacer(Modifier.width(8.dp))
            Text("Web", fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
        }

        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { context ->
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    webViewClient = WebViewClient()
                    loadUrl(url)
                }
            }
        )
    }
}

