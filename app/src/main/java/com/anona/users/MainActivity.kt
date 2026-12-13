package com.anona.users

import android.os.Bundle
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AnonaApp {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://t.me/AnonaUsers_bot?start=register")
                )
                startActivity(intent)
            }
        }
    }
}

@Composable
fun AnonaApp(onTelegramClick: () -> Unit) {
    val background = Color(0xFF090B12)
    val accent = Color(0xFF9D8CFF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                "ANONA USERS",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(70.dp))

            Text(
                "YOUR DIGITAL WORLD",
                color = accent,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                "Welcome to\nANONA.",
                color = Color.White,
                fontSize = 42.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 48.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                "Discover your digital identity.",
                color = Color.LightGray,
                fontSize = 16.sp
            )
        }

        Button(
            onClick = onTelegramClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = accent
            )
        ) {
            Text(
                "CONTINUE WITH TELEGRAM",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
