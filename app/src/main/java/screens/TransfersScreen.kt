package com.example.ratzon.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ratzon.ui.components.EmptyState
import com.example.ratzon.ui.components.RatzonHeader
import com.example.ratzon.ui.components.RatzonColors

@Composable
fun TransfersScreen() {

    var selectedFilter by remember {
        mutableStateOf("All")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        RatzonHeader(
            title = "Transfers",
            subtitle = "Manage your file activity",
            trailing = "⇅"
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            listOf("All", "Sending", "Receiving").forEach { filter ->

                FilterChip(
                    selected = selectedFilter == filter,
                    onClick = {
                        selectedFilter = filter
                    },
                    label = {
                        Text(filter)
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

        Spacer(modifier = Modifier.height(30.dp))

        EmptyState(
            symbol = "⇅",
            title = "No transfers yet",
            description = "Your uploads, downloads and nearby transfers will appear here."
        )
    }
}