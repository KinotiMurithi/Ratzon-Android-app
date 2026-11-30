package com.example.ratzon.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratzon.data.SelectedFile
import com.example.ratzon.ui.RatzonTab
import com.example.ratzon.utils.formatFileSize
import com.example.ratzon.utils.getFileCategory

object RatzonColors {
    val Background = Color(0xFF090711)
    val SurfaceDark = Color(0xFF151220)
    val SurfaceLight = Color(0xFF1D192B)
    val Purple = Color(0xFF873CFF)
    val PurpleLight = Color(0xFFB58AFF)
    val White = Color(0xFFF7F4FF)
    val Muted = Color(0xFFAAA4BC)
}

@Composable
fun RatzonBottomNavigation(
    selectedTab: RatzonTab,
    onTabSelected: (RatzonTab) -> Unit
) {

    NavigationBar(
        containerColor = RatzonColors.SurfaceDark,
        contentColor = RatzonColors.White
    ) {

        RatzonTab.entries.forEach { tab ->

            NavigationBarItem(
                selected = selectedTab == tab,
                onClick = {
                    onTabSelected(tab)
                },
                icon = {
                    Text(
                        text = tab.symbol,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                label = {
                    Text(
                        text = tab.title,
                        fontSize = 11.sp
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RatzonColors.PurpleLight,
                    selectedTextColor = RatzonColors.PurpleLight,
                    indicatorColor = RatzonColors.Purple.copy(alpha = 0.20f),
                    unselectedIconColor = RatzonColors.Muted,
                    unselectedTextColor = RatzonColors.Muted
                )
            )
        }
    }
}

@Composable
fun RatzonHeader(
    title: String,
    subtitle: String,
    trailing: String? = null
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 24.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {

            Text(
                text = title,
                color = RatzonColors.White,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = subtitle,
                color = RatzonColors.Muted,
                fontSize = 13.sp
            )
        }

        if (trailing != null) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        RatzonColors.SurfaceLight,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = trailing,
                    color = RatzonColors.PurpleLight,
                    fontSize = 21.sp
                )
            }
        }
    }
}

@Composable
fun SelectedFileCard(
    file: SelectedFile,
    onRemove: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                RatzonColors.SurfaceDark,
                RoundedCornerShape(15.dp)
            )
            .padding(13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(43.dp)
                .background(
                    RatzonColors.Purple.copy(alpha = 0.17f),
                    RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = when {
                    file.mimeType.startsWith("video/") -> "▶"
                    file.mimeType.startsWith("image/") -> "▧"
                    file.mimeType.startsWith("audio/") -> "♫"
                    else -> "▤"
                },
                color = RatzonColors.PurpleLight,
                fontSize = 21.sp
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = file.name,
                color = RatzonColors.White,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "${getFileCategory(file.mimeType)}  •  ${formatFileSize(file.sizeBytes)}",
                color = RatzonColors.Muted,
                fontSize = 10.sp
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = "×",
            color = RatzonColors.PurpleLight,
            fontSize = 25.sp,
            modifier = Modifier
                .clickable(onClick = onRemove)
                .padding(5.dp)
        )
    }
}

@Composable
fun ActionCard(
    modifier: Modifier = Modifier,
    symbol: String,
    title: String,
    description: String,
    highlighted: Boolean,
    onClick: () -> Unit
) {

    Card(
        modifier = modifier
            .height(155.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (highlighted) {
                RatzonColors.Purple
            } else {
                RatzonColors.SurfaceDark
            }
        ),
        shape = RoundedCornerShape(19.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = symbol,
                fontSize = 29.sp,
                color = RatzonColors.White,
                fontWeight = FontWeight.Bold
            )

            Column {
                Text(
                    text = title,
                    color = RatzonColors.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = description,
                    color = RatzonColors.White.copy(alpha = 0.75f),
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
fun SectionHeading(
    title: String,
    action: String? = null,
    onActionClick: (() -> Unit)? = null
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = title,
            color = RatzonColors.White,
            fontWeight = FontWeight.Bold,
            fontSize = 17.sp
        )

        if (action != null) {
            Text(
                text = action,
                color = RatzonColors.PurpleLight,
                fontSize = 12.sp,
                modifier = Modifier.clickable {
                    onActionClick?.invoke()
                }
            )
        }
    }
}

@Composable
fun EmptyState(
    symbol: String,
    title: String,
    description: String
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 35.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(75.dp)
                .background(
                    RatzonColors.SurfaceLight,
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = symbol,
                color = RatzonColors.PurpleLight,
                fontSize = 34.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = title,
            color = RatzonColors.White,
            fontWeight = FontWeight.Bold,
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = description,
            color = RatzonColors.Muted,
            fontSize = 12.sp,
            lineHeight = 19.sp,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
    }
}

@Composable
fun ProfileOption(
    title: String,
    description: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp)
            .background(
                RatzonColors.SurfaceDark,
                RoundedCornerShape(14.dp)
            )
            .clickable {
                // Settings functionality will be added later.
            }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = title,
                color = RatzonColors.White,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = description,
                color = RatzonColors.Muted,
                fontSize = 11.sp
            )
        }

        Text(
            text = "›",
            color = RatzonColors.PurpleLight,
            fontSize = 25.sp
        )
    }
}