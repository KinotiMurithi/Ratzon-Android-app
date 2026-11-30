package com.example.ratzon.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratzon.ui.components.EmptyState
import com.example.ratzon.ui.components.RatzonColors
import com.example.ratzon.ui.components.RatzonHeader
import com.example.ratzon.ui.components.SectionHeading

@Composable
fun CloudScreen() {

    var selectedCategory by remember {
        mutableStateOf("All files")
    }

    val categories = listOf(
        "All files",
        "Videos",
        "Photos",
        "Documents"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        RatzonHeader(
            title = "Ratzon Cloud",
            subtitle = "Your private file library",
            trailing = "☁"
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = RatzonColors.SurfaceLight
            ),
            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "STORAGE",
                    color = RatzonColors.PurpleLight,
                    fontSize = 11.sp,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Your cloud space",
                    color = RatzonColors.White,
                    fontSize = 20.sp,
                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = "Storage information will appear here once your account is connected.",
                    color = RatzonColors.Muted,
                    fontSize = 12.sp,
                    lineHeight = 18.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .background(
                            androidx.compose.ui.graphics.Color(0xFF302A3D),
                            CircleShape
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(26.dp))

        Button(
            onClick = {
                // Cloud upload will be implemented in a later milestone.
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = RatzonColors.Purple
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "+   Upload files",
                color = RatzonColors.White,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        SectionHeading(
            title = "Your files"
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            categories.forEach { category ->

                FilterChip(
                    selected = selectedCategory == category,
                    onClick = {
                        selectedCategory = category
                    },
                    label = {
                        Text(category)
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = RatzonColors.Purple,
                        selectedLabelColor = RatzonColors.White,
                        containerColor = RatzonColors.SurfaceDark,
                        labelColor = RatzonColors.Muted
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        EmptyState(
            symbol = "☁",
            title = "Your library is empty",
            description = "Upload your first file to access it from anywhere."
        )
    }
}