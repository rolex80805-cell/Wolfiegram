package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.PlayCircleOutline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.ui.theme.BlueToCyanGradient
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GlassBorderColor
import com.example.ui.theme.GlassBorderSubtle
import com.example.ui.theme.GlassWhiteHigh
import com.example.ui.theme.GlassWhiteLow
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.NeonPurple
import com.example.ui.viewmodel.NovaTab

@Composable
fun NovaBottomBar(
    currentTab: NovaTab,
    onTabSelected: (NovaTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 14.dp, vertical = 8.dp)
            .shadow(24.dp, shape = RoundedCornerShape(32.dp), spotColor = NeonPurple),
        shape = RoundedCornerShape(32.dp),
        color = Color.Black.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, GlassBorderColor),
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.12f),
                            Color.White.copy(alpha = 0.03f)
                        )
                    )
                )
                .height(66.dp)
                .padding(horizontal = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavTabItem(
                tab = NovaTab.FEED,
                activeIcon = Icons.Filled.Home,
                inactiveIcon = Icons.Outlined.Home,
                isSelected = currentTab == NovaTab.FEED,
                testTag = "nav_tab_feed",
                onClick = { onTabSelected(NovaTab.FEED) }
            )

            NavTabItem(
                tab = NovaTab.EXPLORE,
                activeIcon = Icons.Filled.Search,
                inactiveIcon = Icons.Outlined.Search,
                isSelected = currentTab == NovaTab.EXPLORE,
                testTag = "nav_tab_explore",
                onClick = { onTabSelected(NovaTab.EXPLORE) }
            )

            // Center Floating Camera Action Button with Radial Glow
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.padding(horizontal = 2.dp)
            ) {
                // Ambient Glow backdrop
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    ElectricBlue.copy(alpha = 0.7f),
                                    NeonCyan.copy(alpha = 0.4f),
                                    Color.Transparent
                                )
                            )
                        )
                )

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(BlueToCyanGradient)
                        .border(1.5.dp, Color.White.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
                        .clickable { onTabSelected(NovaTab.CAMERA) }
                        .testTag("nav_tab_camera"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.CameraAlt,
                        contentDescription = "Camera",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            NavTabItem(
                tab = NovaTab.REELS,
                activeIcon = Icons.Filled.PlayCircle,
                inactiveIcon = Icons.Outlined.PlayCircleOutline,
                isSelected = currentTab == NovaTab.REELS,
                testTag = "nav_tab_reels",
                onClick = { onTabSelected(NovaTab.REELS) }
            )

            NavTabItem(
                tab = NovaTab.CHAT,
                activeIcon = Icons.Filled.ChatBubble,
                inactiveIcon = Icons.Outlined.ChatBubbleOutline,
                isSelected = currentTab == NovaTab.CHAT,
                testTag = "nav_tab_chat",
                onClick = { onTabSelected(NovaTab.CHAT) }
            )

            NavTabItem(
                tab = NovaTab.PROFILE,
                activeIcon = Icons.Filled.Person,
                inactiveIcon = Icons.Outlined.PersonOutline,
                isSelected = currentTab == NovaTab.PROFILE,
                testTag = "nav_tab_profile",
                onClick = { onTabSelected(NovaTab.PROFILE) }
            )
        }
    }
}

@Composable
private fun NavTabItem(
    tab: NovaTab,
    activeIcon: ImageVector,
    inactiveIcon: ImageVector,
    isSelected: Boolean,
    testTag: String,
    onClick: () -> Unit
) {
    val iconColor by animateColorAsState(
        targetValue = if (isSelected) Color.White else Color.White.copy(alpha = 0.5f),
        label = "tab_color"
    )

    Box(
        modifier = Modifier
            .size(42.dp)
            .clip(CircleShape)
            .background(if (isSelected) GlassWhiteHigh else Color.Transparent)
            .border(
                1.dp,
                if (isSelected) GlassBorderColor else Color.Transparent,
                CircleShape
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (isSelected) activeIcon else inactiveIcon,
            contentDescription = tab.name,
            tint = iconColor,
            modifier = Modifier.size(22.dp)
        )
    }
}

