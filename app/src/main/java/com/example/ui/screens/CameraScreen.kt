package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.CameraRoll
import androidx.compose.material.icons.filled.Cameraswitch
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEmotions
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.FilterDrama
import androidx.compose.material.icons.filled.FlashOff
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ArFilter
import com.example.ui.theme.BlueToCyanGradient
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSlate
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GlassBorderColor
import com.example.ui.theme.GlassBorderSubtle
import com.example.ui.theme.GlassWhiteHigh
import com.example.ui.theme.GlassWhiteLow
import com.example.ui.theme.GlassWhiteMedium
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.StoryRingGradient
import com.example.ui.viewmodel.NovaViewModel

@Composable
fun CameraScreen(
    viewModel: NovaViewModel,
    modifier: Modifier = Modifier
) {
    val selectedFilter by viewModel.selectedFilter.collectAsState()
    val isFrontCamera by viewModel.isFrontCamera.collectAsState()
    val isFlashOn by viewModel.isFlashOn.collectAsState()
    val userProfile by viewModel.userProfile.collectAsState()
    val chatThreads by viewModel.chatThreads.collectAsState()
    val streakToastMessage by viewModel.streakToastMessage.collectAsState()
    val arFilters = viewModel.arFilters

    var filterIntensity by remember { mutableFloatStateOf(0.75f) }
    var captureMode by remember { mutableStateOf("PHOTO") }
    var isTimerActive by remember { mutableStateOf(false) }
    var isNightMode by remember { mutableStateOf(false) }
    var isGridOn by remember { mutableStateOf(false) }

    // Captured Snap State
    var isSnapCaptured by remember { mutableStateOf(false) }
    var snapCaptionText by remember { mutableStateOf("") }
    var showSendToDialog by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DarkBackground)
            .testTag("camera_screen")
    ) {
        // Fullscreen Live Viewfinder Image with AR Lens Overlay
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(
                    id = if (isFrontCamera) R.drawable.img_profile_avatar_1_1785248623096
                    else R.drawable.img_hero_story_1_1785248643117
                ),
                contentDescription = "Camera Viewfinder",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Snapchat Lens Filter Radial Color Tint Effect
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                Color(selectedFilter.colorHex).copy(alpha = filterIntensity * 0.40f),
                                Color.Transparent,
                                Color.Black.copy(alpha = if (isNightMode) 0.7f else 0.4f)
                            )
                        )
                    )
            )

            // Grid Lines Overlay if enabled
            if (isGridOn) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .border(1.dp, Color.White.copy(alpha = 0.25f))
                )
            }
        }

        if (!isSnapCaptured) {
            // Live Snapchat Camera View Controls

            // Top Header Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp, start = 18.dp, end = 18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // User Story Streak Badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(DarkSlate.copy(alpha = 0.85f))
                        .border(1.dp, GlassBorderColor, RoundedCornerShape(20.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "🔥 ${userProfile.streakDays}",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Streak",
                            style = MaterialTheme.typography.labelSmall,
                            color = NeonCyan
                        )
                    }
                }

                // AR Lens Badge Indicator
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Brush.horizontalGradient(listOf(RoyalPurple.copy(0.8f), ElectricBlue.copy(0.8f))))
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = getFilterIcon(selectedFilter.iconName),
                            contentDescription = "Filter",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = selectedFilter.name,
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                    }
                }
            }

            // Right-side Snapchat Tool Column
            Column(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 110.dp, end = 16.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(DarkSlate.copy(alpha = 0.7f))
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IconButton(
                    onClick = { viewModel.toggleCameraFacing() },
                    modifier = Modifier.testTag("camera_flip_toggle")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Cameraswitch,
                        contentDescription = "Flip",
                        tint = Color.White
                    )
                }

                IconButton(
                    onClick = { viewModel.toggleFlash() },
                    modifier = Modifier.testTag("camera_flash_toggle")
                ) {
                    Icon(
                        imageVector = if (isFlashOn) Icons.Filled.FlashOn else Icons.Filled.FlashOff,
                        contentDescription = "Flash",
                        tint = if (isFlashOn) ElectricBlue else Color.White
                    )
                }

                IconButton(
                    onClick = { isTimerActive = !isTimerActive },
                    modifier = Modifier.testTag("camera_timer_toggle")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Timer,
                        contentDescription = "Timer",
                        tint = if (isTimerActive) NeonCyan else Color.White
                    )
                }

                IconButton(onClick = { isNightMode = !isNightMode }) {
                    Icon(
                        imageVector = Icons.Filled.NightsStay,
                        contentDescription = "Night Mode",
                        tint = if (isNightMode) RoyalPurple else Color.White
                    )
                }

                IconButton(onClick = { isGridOn = !isGridOn }) {
                    Icon(
                        imageVector = Icons.Filled.GridOn,
                        contentDescription = "Grid",
                        tint = if (isGridOn) NeonCyan else Color.White
                    )
                }
            }

            // Bottom Snapchat Lens Carousel & Shutter Controls
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(bottom = 90.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Filter Intensity Slider
                Row(
                    modifier = Modifier
                        .fillMaxWidth(0.75f)
                        .padding(bottom = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Lens Intensity",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Slider(
                        value = filterIntensity,
                        onValueChange = { filterIntensity = it },
                        valueRange = 0f..1f,
                        colors = SliderDefaults.colors(
                            thumbColor = ElectricBlue,
                            activeTrackColor = ElectricBlue,
                            inactiveTrackColor = Color.White.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }

                // Snapchat Lenses Carousel
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .testTag("ar_filters_carousel")
                ) {
                    items(arFilters) { filter ->
                        val isSelected = filter.id == selectedFilter.id

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable { viewModel.selectArFilter(filter) }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(58.dp)
                                    .clip(CircleShape)
                                    .background(DarkSlate.copy(alpha = 0.9f))
                                    .border(
                                        width = if (isSelected) 3.dp else 1.dp,
                                        brush = if (isSelected) StoryRingGradient else Brush.linearGradient(
                                            listOf(GlassBorderColor, GlassBorderColor)
                                        ),
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = getFilterIcon(filter.iconName),
                                    contentDescription = filter.name,
                                    tint = Color(filter.colorHex),
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = filter.name,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    fontSize = 11.sp
                                ),
                                color = if (isSelected) ElectricBlue else Color.White.copy(alpha = 0.7f)
                            )
                        }
                    }
                }

                // Modes Tab Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    listOf("SNAP", "STORY", "SPECS", "DISCOVER").forEach { mode ->
                        Text(
                            text = mode,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (captureMode == mode) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 12.sp
                            ),
                            color = if (captureMode == mode) ElectricBlue else Color.White.copy(alpha = 0.6f),
                            modifier = Modifier
                                .clickable { captureMode = mode }
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }
                }

                // Snapchat Shutter Button (Outer Ring + Inner Circle)
                Box(
                    modifier = Modifier
                        .size(84.dp)
                        .clip(CircleShape)
                        .background(StoryRingGradient)
                        .padding(4.dp)
                        .clickable { isSnapCaptured = true }
                        .testTag("camera_shutter_button"),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                            .background(DarkBackground)
                            .padding(6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                                .background(Color.White)
                        )
                    }
                }
            }
        } else {
            // Snapchat Post-Capture Screen View

            // Top Snapchat Editing Toolbar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp, start = 16.dp, end = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        isSnapCaptured = false
                        snapCaptionText = ""
                    },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(DarkSlate.copy(alpha = 0.8f))
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Discard",
                        tint = Color.White
                    )
                }

                // Snapchat Editing Tools Cluster
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .background(DarkSlate.copy(alpha = 0.8f))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(onClick = { }) {
                        Icon(imageVector = Icons.Filled.TextFields, contentDescription = "Text", tint = Color.White)
                    }
                    IconButton(onClick = { }) {
                        Icon(imageVector = Icons.Filled.Edit, contentDescription = "Draw", tint = Color.White)
                    }
                    IconButton(onClick = { }) {
                        Icon(imageVector = Icons.Filled.EmojiEmotions, contentDescription = "Sticker", tint = Color.White)
                    }
                    IconButton(onClick = { }) {
                        Icon(imageVector = Icons.Filled.MusicNote, contentDescription = "Music", tint = Color.White)
                    }
                }
            }

            // Center Snap Caption Box Overlay
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth(0.9f)
            ) {
                OutlinedTextField(
                    value = snapCaptionText,
                    onValueChange = { snapCaptionText = it },
                    placeholder = {
                        Text(
                            "Tap to add a Snapchat caption... ✨",
                            color = Color.White.copy(alpha = 0.6f)
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.Black.copy(alpha = 0.65f),
                        unfocusedContainerColor = Color.Black.copy(alpha = 0.5f),
                        focusedBorderColor = ElectricBlue,
                        unfocusedBorderColor = GlassBorderColor,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),
                    singleLine = true
                )
            }

            // Bottom Post-Capture Action Bar (Save, Add to Story 🔥, Send To Direct DM ➡️)
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, bottom = 95.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Save to Memories Button
                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(DarkSlate.copy(0.9f))
                        .border(1.dp, GlassBorderColor, CircleShape)
                        .size(52.dp)
                ) {
                    Icon(imageVector = Icons.Filled.Download, contentDescription = "Save", tint = Color.White)
                }

                // Add to My Story (Maintains Story Streak 🔥)
                Button(
                    onClick = {
                        viewModel.postStorySnap(
                            storyImageRes = if (isFrontCamera) R.drawable.img_profile_avatar_1_1785248623096 else R.drawable.img_hero_story_1_1785248643117,
                            caption = snapCaptionText,
                            filterName = selectedFilter.name
                        )
                        isSnapCaptured = false
                        snapCaptionText = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkSlate),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorderColor),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.height(52.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "🔥 Add to Story", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }

                // Send Direct Snap To Friends
                Button(
                    onClick = { showSendToDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.height(52.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "Send To", color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(imageVector = Icons.Filled.Send, contentDescription = "Send", tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }

        // Send To Direct Friends Dialog (Snapchat / IG Direct Style)
        if (showSendToDialog) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.8f))
                    .clickable { showSendToDialog = false }
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = false) { },
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSlate),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorderColor)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Send Direct Snap 📸",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.White
                            )
                            IconButton(onClick = { showSendToDialog = false }) {
                                Icon(imageVector = Icons.Filled.Close, contentDescription = "Close", tint = Color.White)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        chatThreads.forEach { thread ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable {
                                        viewModel.sendDirectSnap(thread.recipientName, R.drawable.img_hero_story_1_1785248643117, snapCaptionText)
                                        showSendToDialog = false
                                        isSnapCaptured = false
                                        snapCaptionText = ""
                                    }
                                    .padding(vertical = 10.dp, horizontal = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(id = thread.recipientAvatarRes),
                                    contentDescription = thread.recipientName,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(CircleShape)
                                )

                                Spacer(modifier = Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = thread.recipientName,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White
                                    )
                                    Text(
                                        text = "🔥 ${thread.streakDays} Day Streak",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ElectricBlue
                                    )
                                }

                                Icon(
                                    imageVector = Icons.Filled.Send,
                                    contentDescription = "Send",
                                    tint = ElectricBlue
                                )
                            }
                        }
                    }
                }
            }
        }

        // Toast / Banner for Story Streak Updates
        streakToastMessage?.let { msg ->
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 95.dp, start = 20.dp, end = 20.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(BlueToCyanGradient)
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = msg,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                        modifier = Modifier.weight(1f)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = { viewModel.dismissStreakToast() },
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(imageVector = Icons.Filled.Close, contentDescription = "Close", tint = Color.White)
                    }
                }
            }
        }
    }
}

private fun getFilterIcon(iconName: String): ImageVector {
    return when (iconName) {
        "AutoAwesome" -> Icons.Filled.AutoAwesome
        "FilterDrama" -> Icons.Filled.FilterDrama
        "Face" -> Icons.Filled.Face
        "WbSunny" -> Icons.Filled.WbSunny
        "CameraRoll" -> Icons.Filled.CameraRoll
        "Code" -> Icons.Filled.Code
        "Biotech" -> Icons.Filled.Biotech
        "FlashOn" -> Icons.Filled.FlashOn
        else -> Icons.Filled.AutoAwesome
    }
}
