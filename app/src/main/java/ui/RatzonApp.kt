package com.example.ratzon.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import com.example.ratzon.data.SelectedFile
import com.example.ratzon.ui.components.RatzonBottomNavigation
import com.example.ratzon.ui.components.RatzonColors
import com.example.ratzon.ui.screens.CloudScreen
import com.example.ratzon.ui.screens.NearbyScreen
import com.example.ratzon.ui.screens.ProfileScreen
import com.example.ratzon.ui.screens.TransfersScreen
import com.example.ratzon.utils.readSelectedFile

enum class RatzonTab(
    val title: String,
    val symbol: String
) {
    NEARBY("Nearby", "⌁"),
    CLOUD("Cloud", "☁"),
    TRANSFERS("Transfers", "⇅"),
    PROFILE("Profile", "●")
}

@Composable
fun RatzonApp() {

    val context = LocalContext.current
    val activity = context as? Activity
    val contentResolver = context.contentResolver

    var selectedTab by remember {
        mutableStateOf(RatzonTab.NEARBY)
    }

    var showExitDialog by remember {
        mutableStateOf(false)
    }

    val selectedFiles = remember {
        mutableStateListOf<SelectedFile>()
    }

    val filePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments()
    ) { uris ->

        uris.forEach { uri ->

            try {
                contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: SecurityException) {
                // Some document providers do not support persistent access.
            }

            if (selectedFiles.none { it.uri == uri }) {
                selectedFiles.add(
                    readSelectedFile(contentResolver, uri)
                )
            }
        }
    }

    BackHandler {
        if (showExitDialog) {
            showExitDialog = false
        } else if (selectedTab != RatzonTab.NEARBY) {
            selectedTab = RatzonTab.NEARBY
        } else {
            showExitDialog = true
        }
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = RatzonColors.Purple,
            secondary = RatzonColors.PurpleLight,
            background = RatzonColors.Background,
            surface = RatzonColors.SurfaceDark,
            onPrimary = RatzonColors.White,
            onBackground = RatzonColors.White,
            onSurface = RatzonColors.White
        )
    ) {

        Scaffold(
            containerColor = RatzonColors.Background,
            bottomBar = {
                RatzonBottomNavigation(
                    selectedTab = selectedTab,
                    onTabSelected = {
                        selectedTab = it
                    }
                )
            }
        ) { padding ->

            androidx.compose.foundation.layout.Box(
                modifier = androidx.compose.ui.Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {

                when (selectedTab) {

                    RatzonTab.NEARBY -> NearbyScreen(
                        selectedFiles = selectedFiles,
                        onSelectFiles = {
                            filePicker.launch(arrayOf("*/*"))
                        },
                        onRemoveFile = { file ->
                            selectedFiles.remove(file)
                        },
                        onClearFiles = {
                            selectedFiles.clear()
                        },
                        onCloudClick = {
                            selectedTab = RatzonTab.CLOUD
                        },
                        onTransfersClick = {
                            selectedTab = RatzonTab.TRANSFERS
                        }
                    )

                    RatzonTab.CLOUD -> CloudScreen()

                    RatzonTab.TRANSFERS -> TransfersScreen()

                    RatzonTab.PROFILE -> ProfileScreen()
                }
            }
        }

        if (showExitDialog) {
            AlertDialog(
                onDismissRequest = {
                    showExitDialog = false
                },
                containerColor = RatzonColors.SurfaceDark,
                title = {
                    Text(
                        "Exit Ratzon?",
                        color = RatzonColors.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    Text(
                        "Are you sure you want to close the application?",
                        color = RatzonColors.Muted
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            showExitDialog = false
                            activity?.finish()
                        }
                    ) {
                        Text(
                            "Exit",
                            color = RatzonColors.PurpleLight
                        )
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = {
                            showExitDialog = false
                        }
                    ) {
                        Text(
                            "Cancel",
                            color = RatzonColors.Muted
                        )
                    }
                }
            )
        }
    }
}