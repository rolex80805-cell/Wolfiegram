package com.example.data.model

import com.example.R

data class Post(
    val id: String,
    val authorName: String,
    val authorHandle: String,
    val authorAvatarRes: Int = R.drawable.img_profile_avatar_1_1785248623096,
    val postImageRes: Int = R.drawable.img_post_feed_1_1785248663003,
    val caption: String,
    val location: String? = null,
    val likeCount: Int,
    val commentCount: Int,
    val shareCount: Int = 12,
    val isLiked: Boolean = false,
    val isSaved: Boolean = false,
    val isVerified: Boolean = true,
    val timeAgo: String = "2h ago",
    val hashtags: List<String> = listOf("#cyberpunk", "#tech", "#nova"),
    val audioTrack: String? = "Aura - Midnight Echoes"
)

data class Story(
    val id: String,
    val authorName: String,
    val authorAvatarRes: Int = R.drawable.img_profile_avatar_1_1785248623096,
    val storyImageRes: Int = R.drawable.img_hero_story_1_1785248643117,
    val hasUnseenStory: Boolean = true,
    val timestampAgo: String = "3h ago",
    val streakDays: Int = 14,
    val isStreakActive: Boolean = true,
    val pollQuestion: String? = "Dark or Light UI?",
    val pollOptionA: String = "Dark 🌙",
    val pollOptionB: String = "Light ☀️",
    val musicTrack: String? = "Chill Lofi Beats"
)

data class Reel(
    val id: String,
    val creatorName: String,
    val creatorHandle: String,
    val creatorAvatarRes: Int = R.drawable.img_profile_avatar_1_1785248623096,
    val videoBgRes: Int = R.drawable.img_reels_cover_1_1785248679563,
    val caption: String,
    val audioTitle: String = "Original Sound - Nova Creators",
    val likesCount: Int = 45200,
    val commentsCount: Int = 1890,
    val isLiked: Boolean = false,
    val isSaved: Boolean = false
)

data class ChatMessage(
    val id: String,
    val senderId: String,
    val senderName: String,
    val senderAvatarRes: Int = R.drawable.img_profile_avatar_1_1785248623096,
    val text: String,
    val time: String,
    val isFromMe: Boolean = false,
    val isVoiceMessage: Boolean = false,
    val voiceDurationSeconds: Int = 0,
    val isDisappearing: Boolean = false,
    val isAiAssistant: Boolean = false,
    val snapImageRes: Int? = null,
    val isSnap: Boolean = false,
    val snapCaption: String? = null
)

data class ChatThread(
    val id: String,
    val recipientName: String,
    val recipientHandle: String,
    val recipientAvatarRes: Int = R.drawable.img_profile_avatar_1_1785248623096,
    val lastMessage: String,
    val timeAgo: String,
    val unreadCount: Int = 0,
    val isOnline: Boolean = true,
    val streakDays: Int = 14,
    val hasUnseenStory: Boolean = false,
    val isAiAssistant: Boolean = false,
    val noteText: String? = null
)

data class IgNote(
    val id: String,
    val userName: String,
    val avatarRes: Int,
    val noteText: String,
    val isOnline: Boolean = true
)

data class UserProfile(
    val username: String = "alex_vortex",
    val displayName: String = "Alex Vortex",
    val bio: String = "✨ Digital Creator & AI Explorer\n🚀 Building the future of social UI",
    val website: String = "https://nova.app/alex",
    val profileImageRes: Int = R.drawable.img_profile_avatar_1_1785248623096,
    val coverImageRes: Int = R.drawable.img_hero_story_1_1785248643117,
    val followersCount: Int = 124500,
    val followingCount: Int = 482,
    val postsCount: Int = 156,
    val streakDays: Int = 14,
    val isStreakMaintainedToday: Boolean = true,
    val isVerified: Boolean = true,
    val isPrivate: Boolean = false,
    val isCreatorAccount: Boolean = true,
    val isSubscribedVerified: Boolean = true
)

data class ArFilter(
    val id: String,
    val name: String,
    val iconName: String,
    val colorHex: Long,
    val description: String
)
