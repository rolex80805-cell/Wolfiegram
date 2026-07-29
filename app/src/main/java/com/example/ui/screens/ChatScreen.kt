package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ChatMessage
import com.example.data.model.ChatThread
import com.example.data.model.IgNote
import com.example.ui.components.FrostedGlassBackground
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
import com.example.ui.viewmodel.NovaTab
import com.example.ui.viewmodel.NovaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    viewModel: NovaViewModel,
    modifier: Modifier = Modifier
) {
    val chatThreads by viewModel.chatThreads.collectAsState()
    val activeChatThread by viewModel.activeChatThread.collectAsState()
    val igNotes by viewModel.igNotes.collectAsState()
    val chatMessages by viewModel.chatMessages.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategoryTab by remember { mutableStateOf("Primary") }
    var inputText by remember { mutableStateOf("") }
    var isDisappearingMode by remember { mutableStateOf(false) }
    var activeCallType by remember { mutableStateOf<String?>(null) }

    FrostedGlassBackground(modifier = modifier) {
        if (activeChatThread == null) {
            // Instagram DM Inbox List View
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Direct Messages",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = { viewModel.setTab(NovaTab.CAMERA) },
                                modifier = Modifier.testTag("dm_camera_shortcut")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CameraAlt,
                                    contentDescription = "Snap Camera",
                                    tint = Color.White
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                    )
                },
                containerColor = Color.Transparent
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    // Search Input Field
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search messages or friends...", color = Color.White.copy(0.5f)) },
                            leadingIcon = {
                                Icon(imageVector = Icons.Filled.Search, contentDescription = "Search", tint = Color.White.copy(0.6f))
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedContainerColor = GlassWhiteLow,
                                focusedContainerColor = GlassWhiteMedium,
                                unfocusedBorderColor = GlassBorderSubtle,
                                focusedBorderColor = ElectricBlue,
                                unfocusedTextColor = Color.White,
                                focusedTextColor = Color.White
                            ),
                            singleLine = true
                        )
                    }

                    // Instagram Notes & Active Friends Top Horizontal Bar
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                    ) {
                        items(igNotes) { note ->
                            IgNoteItem(
                                note = note,
                                onClick = {
                                    val match = chatThreads.find { it.recipientName.contains(note.userName, ignoreCase = true) }
                                    viewModel.selectChatThread(match ?: chatThreads.first())
                                }
                            )
                        }
                    }

                    // Direct Category Selector Tabs (Primary, General, Requests, Aura AI)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("Primary", "General", "Requests", "Aura AI 🤖").forEach { tab ->
                            val isSelected = selectedCategoryTab == tab
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (isSelected) ElectricBlue.copy(alpha = 0.25f) else Color.Transparent)
                                    .border(
                                        width = 1.dp,
                                        color = if (isSelected) ElectricBlue else Color.Transparent,
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .clickable { selectedCategoryTab = tab }
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = tab,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    ),
                                    color = if (isSelected) Color.White else Color.White.copy(0.6f)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Inbox Threads List
                    val filteredThreads = chatThreads.filter {
                        it.recipientName.contains(searchQuery, ignoreCase = true) ||
                                it.lastMessage.contains(searchQuery, ignoreCase = true)
                    }

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(horizontal = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(filteredThreads, key = { it.id }) { thread ->
                            ChatThreadRow(
                                thread = thread,
                                onClick = { viewModel.selectChatThread(thread) },
                                onCameraClick = { viewModel.setTab(NovaTab.CAMERA) }
                            )
                        }
                    }
                }
            }
        } else {
            // Instagram Active Direct Message View
            val thread = activeChatThread!!

            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(id = thread.recipientAvatarRes),
                                    contentDescription = thread.recipientName,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(CircleShape)
                                        .border(1.dp, GlassBorderColor, CircleShape)
                                )

                                Spacer(modifier = Modifier.width(10.dp))

                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = thread.recipientName,
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "🔥 ${thread.streakDays}",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = ElectricBlue
                                        )
                                    }
                                    Text(
                                        text = if (thread.isOnline) "🟢 Active now" else "Active ${thread.timeAgo}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (thread.isOnline) NeonCyan else Color.White.copy(0.5f)
                                    )
                                }
                            }
                        },
                        navigationIcon = {
                            IconButton(onClick = { viewModel.selectChatThread(null) }) {
                                Icon(imageVector = Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                            }
                        },
                        actions = {
                            IconButton(onClick = { activeCallType = "VOICE" }) {
                                Icon(imageVector = Icons.Filled.Call, contentDescription = "Call", tint = ElectricBlue)
                            }
                            IconButton(onClick = { activeCallType = "VIDEO" }) {
                                Icon(imageVector = Icons.Filled.Videocam, contentDescription = "Video Call", tint = NeonCyan)
                            }
                            IconButton(onClick = { isDisappearingMode = !isDisappearingMode }) {
                                Icon(
                                    imageVector = Icons.Filled.Timer,
                                    contentDescription = "Timer",
                                    tint = if (isDisappearingMode) ElectricBlue else Color.White.copy(0.6f)
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                    )
                },
                containerColor = Color.Transparent
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    // Chat Message History
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp)
                            .testTag("chat_messages_lazy_column"),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(chatMessages, key = { it.id }) { msg ->
                            ChatMessageItem(message = msg)
                        }
                    }

                    // Instagram DM Input Action Bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { viewModel.setTab(NovaTab.CAMERA) },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(BlueToCyanGradient)
                                .size(42.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.CameraAlt, contentDescription = "Snap Camera", tint = Color.White)
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        OutlinedTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = { Text("Message...", color = Color.White.copy(0.5f)) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("chat_input_text"),
                            shape = RoundedCornerShape(24.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedContainerColor = DarkSlate,
                                focusedContainerColor = DarkSlate,
                                unfocusedBorderColor = GlassBorderSubtle,
                                focusedBorderColor = ElectricBlue,
                                unfocusedTextColor = Color.White,
                                focusedTextColor = Color.White
                            ),
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        if (inputText.isBlank()) {
                            IconButton(onClick = { viewModel.sendChatMessage("❤️") }) {
                                Icon(imageVector = Icons.Filled.Favorite, contentDescription = "Heart", tint = ElectricBlue)
                            }
                        } else {
                            IconButton(
                                onClick = {
                                    viewModel.sendChatMessage(inputText)
                                    inputText = ""
                                },
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(ElectricBlue)
                                    .testTag("chat_send_button")
                            ) {
                                Icon(imageVector = Icons.Filled.Send, contentDescription = "Send", tint = Color.White)
                            }
                        }
                    }
                }
            }
        }

        // Voice/Video Call Fullscreen Modal
        activeCallType?.let { callType ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(DarkBackground)
                    .testTag("call_screen_overlay"),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_profile_avatar_1_1785248623096),
                        contentDescription = "Avatar",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .border(3.dp, ElectricBlue, CircleShape)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Nova HD $callType Call",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )

                    Text(
                        text = "Connecting with Sophia Lin...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = NeonCyan
                    )

                    Spacer(modifier = Modifier.height(40.dp))

                    IconButton(
                        onClick = { activeCallType = null },
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .background(Color.Red)
                            .testTag("end_call_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CallEnd,
                            contentDescription = "End Call",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun IgNoteItem(note: IgNote, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {
        // IG Note Thought Bubble
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .background(GlassWhiteHigh)
                .border(1.dp, GlassBorderColor, RoundedCornerShape(16.dp))
                .padding(horizontal = 10.dp, vertical = 6.dp)
        ) {
            Text(
                text = note.noteText,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                color = Color.White,
                maxLines = 1
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Box {
            Image(
                painter = painterResource(id = note.avatarRes),
                contentDescription = note.userName,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .border(1.5.dp, StoryRingGradient, CircleShape)
            )

            if (note.isOnline) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(14.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF22C55E))
                        .border(2.dp, DarkBackground, CircleShape)
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = note.userName,
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(0.8f)
        )
    }
}

@Composable
private fun ChatThreadRow(
    thread: ChatThread,
    onClick: () -> Unit,
    onCameraClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = GlassWhiteLow),
        border = BorderStroke(1.dp, GlassBorderSubtle)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                Image(
                    painter = painterResource(id = thread.recipientAvatarRes),
                    contentDescription = thread.recipientName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .border(
                            width = if (thread.hasUnseenStory) 2.dp else 1.dp,
                            brush = if (thread.hasUnseenStory) StoryRingGradient else Brush.linearGradient(listOf(GlassBorderColor, GlassBorderColor)),
                            shape = CircleShape
                        )
                )

                if (thread.isOnline) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .size(14.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF22C55E))
                            .border(2.dp, DarkBackground, CircleShape)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = thread.recipientName,
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "🔥 ${thread.streakDays}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = ElectricBlue
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = thread.lastMessage,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.65f),
                    maxLines = 1
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = thread.timeAgo,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.5f)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (thread.unreadCount > 0) {
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFEF4444)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = thread.unreadCount.toString(),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                ),
                                color = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    IconButton(
                        onClick = onCameraClick,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CameraAlt,
                            contentDescription = "Camera",
                            tint = Color.White.copy(0.7f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChatMessageItem(message: ChatMessage) {
    val bubbleColor = when {
        message.isFromMe -> ElectricBlue
        message.isAiAssistant -> GlassWhiteHigh
        else -> DarkSlate
    }

    val borderColor = when {
        message.isFromMe -> NeonCyan.copy(alpha = 0.4f)
        message.isAiAssistant -> ElectricBlue.copy(alpha = 0.5f)
        else -> GlassBorderSubtle
    }

    val alignment = if (message.isFromMe) Alignment.End else Alignment.Start

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = alignment
    ) {
        Row(
            verticalAlignment = Alignment.Bottom,
            horizontalArrangement = if (message.isFromMe) Arrangement.End else Arrangement.Start
        ) {
            if (!message.isFromMe) {
                Image(
                    painter = painterResource(id = message.senderAvatarRes),
                    contentDescription = message.senderName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(32.dp)
                        .clip(CircleShape)
                        .border(1.dp, GlassBorderColor, CircleShape)
                )
            }

            Card(
                shape = RoundedCornerShape(
                    topStart = 20.dp,
                    topEnd = 20.dp,
                    bottomStart = if (message.isFromMe) 20.dp else 4.dp,
                    bottomEnd = if (message.isFromMe) 4.dp else 20.dp
                ),
                colors = CardDefaults.cardColors(containerColor = bubbleColor),
                border = BorderStroke(1.dp, borderColor),
                modifier = Modifier.testTag("chat_bubble_${message.id}")
            ) {
                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                    if (message.isAiAssistant) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = "AI",
                                tint = NeonCyan,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Aura AI",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = NeonCyan
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                    }

                    if (message.isSnap && message.snapImageRes != null) {
                        Box(
                            modifier = Modifier
                                .size(width = 180.dp, height = 220.dp)
                                .clip(RoundedCornerShape(14.dp))
                        ) {
                            Image(
                                painter = painterResource(id = message.snapImageRes),
                                contentDescription = "Snap",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .fillMaxWidth()
                                    .background(Color.Black.copy(0.5f))
                                    .padding(6.dp)
                            ) {
                                Text(text = "📸 Snap", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }

                    Text(
                        text = message.text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = message.time,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.6f),
                        modifier = Modifier.align(Alignment.End)
                    )
                }
            }
        }
    }
}
