package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_posts")
data class PostEntity(
    @PrimaryKey val id: String,
    val authorName: String,
    val authorHandle: String,
    val authorAvatarRes: Int,
    val postImageRes: Int,
    val caption: String,
    val location: String?,
    val likeCount: Int,
    val commentCount: Int,
    val isLiked: Boolean,
    val isSaved: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey val id: String,
    val senderId: String,
    val senderName: String,
    val senderAvatarRes: Int,
    val text: String,
    val time: String,
    val isFromMe: Boolean,
    val isVoiceMessage: Boolean,
    val voiceDurationSeconds: Int,
    val isDisappearing: Boolean,
    val isAiAssistant: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
