package com.example.ratzon.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratzon.ui.components.ProfileOption
import com.example.ratzon.ui.components.RatzonColors
import com.example.ratzon.ui.components.RatzonHeader

@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        RatzonHeader(
            title = "Profile",
            subtitle = "Your account and settings",
            trailing = "●"
        )

        Box(
            modifier = Modifier
                .size(85.dp)
                .background(
                    RatzonColors.Purple.copy(alpha = 0.20f),
                    CircleShape
                )
                .align(Alignment.CenterHorizontally),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "R",
                color = RatzonColors.PurpleLight,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Ratzon User",
            color = RatzonColors.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Text(
            text = "Sign-in will be available after backend integration.",
            color = RatzonColors.Muted,
            fontSize = 12.sp,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 5.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "ACCOUNT",
            color = RatzonColors.PurpleLight,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProfileOption("Personal information", "Manage your account")
        ProfileOption("Storage and usage", "View your cloud storage")
        ProfileOption("Friends and invitations", "Manage private access")

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "PREFERENCES",
            color = RatzonColors.PurpleLight,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        ProfileOption("Notifications", "Transfer notifications")
        ProfileOption("Privacy and security", "Control your privacy")
        ProfileOption("About Ratzon", "Application information")

        Spacer(modifier = Modifier.height(20.dp))
    }
}