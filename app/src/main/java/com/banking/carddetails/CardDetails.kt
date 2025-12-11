package com.banking.carddetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Payment
import androidx.compose.material.icons.outlined.Receipt
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import com.banking.carddetails.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CardDetailsScreen(
    onBack: () -> Unit = {},
    onOpenSubscriptions: () -> Unit = {},
    onOpenSubscriptionDetail: () -> Unit = {}
) {
    val background = Brush.verticalGradient(
        listOf(Color(0xFFE6F0F7), Color(0xFFF6F7F9))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 20.dp)
            .navigationBarsPadding()
    ) {
        TopBar(onBack)

        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Account gama universal", color = Color(0xFF5B6770), fontSize = 14.sp)
            Spacer(Modifier.width(8.dp))
            Image(
                painter = painterResource(id = R.drawable.edit_wrapper),
                contentDescription = "Edit",
                modifier = Modifier
                    .width(22.dp)
                    .height(22.dp),
                contentScale = ContentScale.Fit
            )
        }
        Text("15 000.00 MDL", fontSize = 28.sp, fontWeight = FontWeight.SemiBold)

        Spacer(Modifier.height(8.dp))

        CardPreview()

        Spacer(Modifier.height(16.dp))

        ActionRow(onOpenSubscriptions, onOpenSubscriptionDetail)

        Spacer(Modifier.height(18.dp))

        InfoSection(onOpenSubscriptions)

        Spacer(Modifier.height(12.dp))

        PaymentsSection(onOpenSubscriptions, onOpenSubscriptionDetail)
    }
}

@Composable
private fun TopBar(onBack: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BackButton(onBack)
        Spacer(Modifier.weight(1f))
        Icon(imageVector = Icons.Outlined.MoreVert, contentDescription = null, tint = Color(0xFF6F757A))
    }
}

@Composable
private fun CardPreview() {
    Image(
        painter = painterResource(id = R.drawable.card_wrapper),
        contentDescription = "Card",
        modifier = Modifier
            .width(111.dp)
            .height(72.dp),
        contentScale = ContentScale.FillBounds
    )
}

@Composable
private fun ActionRow(
    onOpenSubscriptions: () -> Unit,
    onOpenSubscriptionDetail: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        RoundActionWithImage(
            imageRes = R.drawable.payments_logo,
            label = "Payments",
            onClick = { onOpenSubscriptionDetail() }
        )
        RoundActionWithImage(
            imageRes = R.drawable.transfer_logo,
            label = "Transfer",
            onClick = { onOpenSubscriptions() }
        )
    }
}

@Composable
private fun RoundActionWithImage(imageRes: Int, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(1.dp, Color(0xFFE0E6EA), CircleShape)
                .clickable(
                    interactionSource = MutableInteractionSource(),
                    indication = null
                ) { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = label,
                modifier = Modifier.size(60.dp),
                contentScale = ContentScale.Fit
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = label, fontSize = 13.sp, color = Color(0xFF2E414D))
    }
}

@Composable
private fun InfoSection(onOpenSubscriptions: () -> Unit) {
    Text("Information", fontWeight = FontWeight.SemiBold, color = Color(0xFF5B6770))
    Spacer(Modifier.height(8.dp))
    Image(
        painter = painterResource(id = R.drawable.information_section),
        contentDescription = "Information section",
        modifier = Modifier.fillMaxWidth(),
        contentScale = ContentScale.FillWidth
    )
}

@Composable
private fun PaymentsSection(
    onOpenSubscriptions: () -> Unit,
    onOpenSubscriptionDetail: () -> Unit
) {
    Text("Payments and transfers", fontWeight = FontWeight.SemiBold, color = Color(0xFF5B6770))
    Spacer(Modifier.height(8.dp))
    Image(
        painter = painterResource(id = R.drawable.monthly_subscriptions),
        contentDescription = "Monthly Subscriptions",
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpenSubscriptions() },
        contentScale = ContentScale.FillWidth
    )

    Spacer(Modifier.height(12.dp))

    Text("Upcoming payments", fontWeight = FontWeight.SemiBold, color = Color(0xFF5B6770))
    Spacer(Modifier.height(8.dp))
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        tonalElevation = 2.dp
    ) {
        Column {
            PaymentItem("Amazon", "Tomorrow", "70.00 MDL") { onOpenSubscriptionDetail() }
            PaymentItem("Capcut", "Tomorrow", "100.00 MDL") { onOpenSubscriptionDetail() }
        }
    }
}

@Composable
private fun InfoItem(icon: ImageVector, title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = Color(0xFF2E414D))
        Spacer(Modifier.width(12.dp))
        Text(title, modifier = Modifier.weight(1f))
        Icon(Icons.Outlined.ChevronRight, null, tint = Color(0xFFB4BCC1))
    }
}

@Composable
private fun PaymentItem(name: String, subtitle: String, amount: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val logoResId = getLogoResourceIdForName(name)
        if (logoResId != null) {
            Image(
                painter = painterResource(id = logoResId),
                contentDescription = "$name logo",
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        } else {
            Surface(
                modifier = Modifier.size(38.dp),
                shape = CircleShape,
                color = Color(0xFFEFF2F4)
            ) {}
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(name, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = Color(0xFF6B7478), fontSize = 12.sp)
        }
        Text(amount, fontWeight = FontWeight.SemiBold)
    }
}

private fun getLogoResourceIdForName(name: String): Int? {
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

@Composable
private fun RoundAction(icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(1.dp, Color(0xFFE0E6EA), CircleShape)
                .clickable(
                    interactionSource = MutableInteractionSource(),
                    indication = null
                ) { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = label, tint = Color(0xFF1EA59C), modifier = Modifier.size(26.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = label, fontSize = 13.sp, color = Color(0xFF2E414D))
    }
}

@Composable
private fun MastercardLogoSmall() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(Color(0xFFFF5C5C))
        )
        Box(
            modifier = Modifier
                .offset(x = (-10).dp)
                .size(28.dp)
                .clip(CircleShape)
                .background(Color(0xFFFFB74D))
        )
    }
}

fun Modifier.noRippleClickable(onClick: () -> Unit): Modifier =
    this.clickable(indication = null, interactionSource = MutableInteractionSource()) { onClick() }

@Preview(showBackground = true)
@Composable
private fun PreviewCardDetails() {
    CardDetailsScreen(onBack = {}, onOpenSubscriptions = {}, onOpenSubscriptionDetail = {})
}

@Composable
fun BackButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.6f))
            .border(1.dp, Color(0xFFE0E0E0), CircleShape)
            .clickable(
                indication = null,
                interactionSource = MutableInteractionSource()
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.ArrowBack,
            contentDescription = "Back",
            tint = Color(0xFF555555)
        )
    }
}