package com.example.ratzon.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratzon.data.SelectedFile
import com.example.ratzon.ui.components.*

@Composable
fun NearbyScreen(
    selectedFiles: SnapshotStateList<SelectedFile>,
    onSelectFiles: () -> Unit,
    onRemoveFile: (SelectedFile) -> Unit,
    onClearFiles: () -> Unit,
    onCloudClick: () -> Unit,
    onTransfersClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 22.dp)
    ) {

        RatzonHeader(
            title = "Ratzon",
            subtitle = "Share without limits.",
            trailing = "R"
        )

        Text(
            text = "NEARBY SHARING",
            color = RatzonColors.PurpleLight,
            fontSize = 11.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Share files\nwith nearby devices.",
            color = RatzonColors.White,
            fontSize = 29.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            lineHeight = 36.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Transfer videos, photos and documents directly between devices.",
            color = RatzonColors.Muted,
            fontSize = 14.sp,
            lineHeight = 21.sp
        )

        Spacer(modifier = Modifier.height(25.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            ActionCard(
                modifier = Modifier.weight(1f),
                symbol = "↑",
                title = "Send files",
                description = "Choose files to share",
                highlighted = true,
                onClick = onSelectFiles
            )

            ActionCard(
                modifier = Modifier.weight(1f),
                symbol = "↓",
                title = "Receive",
                description = "Accept incoming files",
                highlighted = false,
                onClick = {
                    // Receiving will be implemented in a later milestone.
                }
            )
        }

        if (selectedFiles.isNotEmpty()) {

            Spacer(modifier = Modifier.height(27.dp))

            SectionHeading(
                title = "Selected files (${selectedFiles.size})",
                action = "Clear all",
                onActionClick = onClearFiles
            )

            Spacer(modifier = Modifier.height(12.dp))

            selectedFiles.forEach { file ->

                SelectedFileCard(
                    file = file,
                    onRemove = {
                        onRemoveFile(file)
                    }
                )

                Spacer(modifier = Modifier.height(9.dp))
            }

            Text(
                text = "Files are selected on your device. Actual transfers will be enabled in a later milestone.",
                color = RatzonColors.Muted,
                fontSize = 11.sp,
                lineHeight = 17.sp
            )

        } else {

            Spacer(modifier = Modifier.height(28.dp))

            SectionHeading(
                title = "Your selected files"
            )

            Spacer(modifier = Modifier.height(12.dp))

            EmptyState(
                symbol = "＋",
                title = "No files selected",
                description = "Tap Send files to browse and select files from your phone."
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        SectionHeading(
            title = "Nearby devices"
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    RatzonColors.SurfaceDark,
                    RoundedCornerShape(20.dp)
                )
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "⌁",
                color = RatzonColors.PurpleLight,
                fontSize = 35.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "No devices discovered yet",
                color = RatzonColors.White,
                fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(7.dp))

            Text(
                text = "Nearby device discovery will be available in a later milestone.",
                color = RatzonColors.Muted,
                fontSize = 12.sp,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = {
                    // Nearby Connections will be connected later.
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = RatzonColors.Purple
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Start discovering",
                    color = RatzonColors.White
                )
            }
        }

        Spacer(modifier = Modifier.height(27.dp))

        SectionHeading(
            title = "Your Ratzon space",
            action = "View transfers",
            onActionClick = onTransfersClick
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    onCloudClick()
                },
            colors = CardDefaults.cardColors(
                containerColor = RatzonColors.SurfaceLight
            ),
            shape = RoundedCornerShape(18.dp)
        ) {

            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            RatzonColors.Purple.copy(alpha = 0.18f),
                            RoundedCornerShape(14.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "☁",
                        fontSize = 24.sp,
                        color = RatzonColors.PurpleLight
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Ratzon Cloud",
                        color = RatzonColors.White,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    )

                    Text(
                        text = "Your private online library",
                        color = RatzonColors.Muted,
                        fontSize = 12.sp
                    )
                }

                Text(
                    text = "→",
                    color = RatzonColors.PurpleLight,
                    fontSize = 22.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}