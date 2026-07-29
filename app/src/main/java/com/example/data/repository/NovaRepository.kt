package com.example.data.repository

import com.example.R
import com.example.data.local.ChatMessageEntity
import com.example.data.local.NovaDao
import com.example.data.local.PostEntity
import com.example.data.model.ArFilter
import com.example.data.model.ChatMessage
import com.example.data.model.Post
import com.example.data.model.Reel
import com.example.data.model.Story
import com.example.data.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

import com.example.data.model.ChatThread
import com.example.data.model.IgNote

class NovaRepository(private val dao: NovaDao) {

    val savedPosts: Flow<List<Post>> = dao.getSavedPosts().map { list ->
        list.map { entity ->
            Post(
                id = entity.id,
                authorName = entity.authorName,
                authorHandle = entity.authorHandle,
                authorAvatarRes = entity.authorAvatarRes,
                postImageRes = entity.postImageRes,
                caption = entity.caption,
                location = entity.location,
                likeCount = entity.likeCount,
                commentCount = entity.commentCount,
                isLiked = entity.isLiked,
                isSaved = true
            )
        }
    }

    val localChatMessages: Flow<List<ChatMessage>> = dao.getChatMessages().map { list ->
        list.map { entity ->
            ChatMessage(
                id = entity.id,
                senderId = entity.senderId,
                senderName = entity.senderName,
                senderAvatarRes = entity.senderAvatarRes,
                text = entity.text,
                time = entity.time,
                isFromMe = entity.isFromMe,
                isVoiceMessage = entity.isVoiceMessage,
                voiceDurationSeconds = entity.voiceDurationSeconds,
                isDisappearing = entity.isDisappearing,
                isAiAssistant = entity.isAiAssistant
            )
        }
    }

    suspend fun savePost(post: Post) {
        dao.savePost(
            PostEntity(
                id = post.id,
                authorName = post.authorName,
                authorHandle = post.authorHandle,
                authorAvatarRes = post.authorAvatarRes,
                postImageRes = post.postImageRes,
                caption = post.caption,
                location = post.location,
                likeCount = post.likeCount,
                commentCount = post.commentCount,
                isLiked = post.isLiked,
                isSaved = true
            )
        )
    }

    suspend fun removeSavedPost(postId: String) {
        dao.deletePost(postId)
    }

    suspend fun insertChatMessage(msg: ChatMessage) {
        dao.insertChatMessage(
            ChatMessageEntity(
                id = msg.id,
                senderId = msg.senderId,
                senderName = msg.senderName,
                senderAvatarRes = msg.senderAvatarRes,
                text = msg.text,
                time = msg.time,
                isFromMe = msg.isFromMe,
                isVoiceMessage = msg.isVoiceMessage,
                voiceDurationSeconds = msg.voiceDurationSeconds,
                isDisappearing = msg.isDisappearing,
                isAiAssistant = msg.isAiAssistant
            )
        )
    }

    fun getInitialPosts(): List<Post> {
        return listOf(
            Post(
                id = "p1",
                authorName = "Sophia Lin",
                authorHandle = "@sophia_cyber",
                authorAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                postImageRes = R.drawable.img_post_feed_1_1785248663003,
                caption = "Late night neon aesthetic reflections in Tokyo. The architecture here hits differently under midnight rain! 🌧️✨",
                location = "Shinjuku, Tokyo",
                likeCount = 3420,
                commentCount = 184,
                isLiked = true,
                timeAgo = "15m ago",
                hashtags = listOf("#TokyoNights", "#Cyberpunk", "#NeonVibes")
            ),
            Post(
                id = "p2",
                authorName = "Alex Vortex",
                authorHandle = "@alex_vortex",
                authorAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                postImageRes = R.drawable.img_hero_story_1_1785248643117,
                caption = "Sunset skyline looking like a futuristic canvas. Built a new AI feature inside Nova today! 🚀 #BuildInPublic",
                location = "San Francisco, CA",
                likeCount = 8920,
                commentCount = 412,
                isLiked = false,
                timeAgo = "1h ago",
                hashtags = listOf("#NovaApp", "#AI", "#FutureUI")
            ),
            Post(
                id = "p3",
                authorName = "Maya Synth",
                authorHandle = "@maya_synth",
                authorAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                postImageRes = R.drawable.img_reels_cover_1_1785248679563,
                caption = "Stage light testing before tonight's live holographic set! Who's tuning in? 🎧🎶",
                location = "Neon Dome Stage",
                likeCount = 15400,
                commentCount = 920,
                isLiked = false,
                timeAgo = "3h ago",
                hashtags = listOf("#LiveSet", "#Holographic", "#EDM")
            )
        )
    }

    fun getInitialStories(): List<Story> {
        return listOf(
            Story(
                id = "s0",
                authorName = "Your Story",
                authorAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                storyImageRes = R.drawable.img_profile_avatar_1_1785248623096,
                hasUnseenStory = false,
                timestampAgo = "Add story"
            ),
            Story(
                id = "s1",
                authorName = "Sophia",
                authorAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                storyImageRes = R.drawable.img_hero_story_1_1785248643117,
                hasUnseenStory = true,
                timestampAgo = "2h ago",
                pollQuestion = "Neon Blue or Magenta?",
                pollOptionA = "Neon Blue 💙",
                pollOptionB = "Magenta 💖"
            ),
            Story(
                id = "s2",
                authorName = "Maya",
                authorAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                storyImageRes = R.drawable.img_reels_cover_1_1785248679563,
                hasUnseenStory = true,
                timestampAgo = "4h ago"
            ),
            Story(
                id = "s3",
                authorName = "Aura AI",
                authorAvatarRes = R.drawable.img_app_icon_1785248606450,
                storyImageRes = R.drawable.img_post_feed_1_1785248663003,
                hasUnseenStory = true,
                timestampAgo = "5h ago"
            )
        )
    }

    fun getInitialReels(): List<Reel> {
        return listOf(
            Reel(
                id = "r1",
                creatorName = "Maya Synth",
                creatorHandle = "@maya_synth",
                creatorAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                videoBgRes = R.drawable.img_reels_cover_1_1785248679563,
                caption = "Live holographic stage performance in 8K HDR! sound on 🔊⚡",
                audioTitle = "Maya Synth - Neon Pulsar (Original Mix)",
                likesCount = 84200,
                commentsCount = 3410
            ),
            Reel(
                id = "r2",
                creatorName = "Alex Vortex",
                creatorHandle = "@alex_vortex",
                creatorAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                videoBgRes = R.drawable.img_hero_story_1_1785248643117,
                caption = "Exploring futuristic architectural views above the clouds 🌆☁️",
                audioTitle = "Aura - Midnight Echoes",
                likesCount = 59100,
                commentsCount = 1820
            ),
            Reel(
                id = "r3",
                creatorName = "Sophia Lin",
                creatorHandle = "@sophia_cyber",
                creatorAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                videoBgRes = R.drawable.img_post_feed_1_1785248663003,
                caption = "Late night coding session with Nova AI caption generator! 🚀💻",
                audioTitle = "Lofi Cyber Beats 2026",
                likesCount = 39800,
                commentsCount = 950
            )
        )
    }

    fun getInitialChatMessages(): List<ChatMessage> {
        return listOf(
            ChatMessage(
                id = "c1",
                senderId = "aura_ai",
                senderName = "Aura AI Assistant 🤖",
                senderAvatarRes = R.drawable.img_app_icon_1785248606450,
                text = "Welcome to Nova! I'm Aura, your AI assistant. You can ask me to generate captions, hashtag ideas, or chat anytime!",
                time = "10:00 AM",
                isFromMe = false,
                isAiAssistant = true
            ),
            ChatMessage(
                id = "c2",
                senderId = "sophia",
                senderName = "Sophia Lin",
                senderAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                text = "Hey! Did you check out the new AR filters in the camera tab?",
                time = "10:14 AM",
                isFromMe = false
            ),
            ChatMessage(
                id = "c3",
                senderId = "user",
                senderName = "You",
                text = "Yes! The Cyberpunk Glow is insane 🔥",
                time = "10:15 AM",
                isFromMe = true
            )
        )
    }

    fun getInitialChatThreads(): List<ChatThread> {
        return listOf(
            ChatThread(
                id = "t_aura",
                recipientName = "Aura AI Assistant 🤖",
                recipientHandle = "@aura_ai",
                recipientAvatarRes = R.drawable.wolfgram_app_logo_1785252844149,
                lastMessage = "Welcome to Wolfgram! Ask me for captions or chat anytime!",
                timeAgo = "Just now",
                unreadCount = 1,
                isOnline = true,
                streakDays = 100,
                hasUnseenStory = true,
                isAiAssistant = true,
                noteText = "Always here for you ✨"
            ),
            ChatThread(
                id = "t_sophia",
                recipientName = "Sophia Lin",
                recipientHandle = "@sophia_cyber",
                recipientAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                lastMessage = "Sent a Snap • 10m ago 📸",
                timeAgo = "10m ago",
                unreadCount = 2,
                isOnline = true,
                streakDays = 15,
                hasUnseenStory = true,
                noteText = "vibing in Tokyo 🌧️"
            ),
            ChatThread(
                id = "t_maya",
                recipientName = "Maya Synth",
                recipientHandle = "@maya_synth",
                recipientAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                lastMessage = "Loved the holographic story snippet! 🔥",
                timeAgo = "1h ago",
                unreadCount = 0,
                isOnline = true,
                streakDays = 22,
                hasUnseenStory = true,
                noteText = "Live stream tonight 🎧"
            ),
            ChatThread(
                id = "t_marcus",
                recipientName = "Marcus Vance",
                recipientHandle = "@marcus_v",
                recipientAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                lastMessage = "Are we maintaining our story streak today? 🔥",
                timeAgo = "3h ago",
                unreadCount = 0,
                isOnline = false,
                streakDays = 8,
                hasUnseenStory = false,
                noteText = "Building new UI 🚀"
            ),
            ChatThread(
                id = "t_elena",
                recipientName = "Elena Rostova",
                recipientHandle = "@elena_design",
                recipientAvatarRes = R.drawable.img_profile_avatar_1_1785248623096,
                lastMessage = "Check out this glassmorphism UI preview!",
                timeAgo = "Yesterday",
                unreadCount = 0,
                isOnline = true,
                streakDays = 5,
                hasUnseenStory = false,
                noteText = "Design review day 🎨"
            )
        )
    }

    fun getInitialIgNotes(): List<IgNote> {
        return listOf(
            IgNote("n0", "Your Note", R.drawable.img_profile_avatar_1_1785248623096, "Share a thought...", true),
            IgNote("n1", "Sophia", R.drawable.img_profile_avatar_1_1785248623096, "Rainy nights in Shinjuku 🌧️", true),
            IgNote("n2", "Maya", R.drawable.img_profile_avatar_1_1785248623096, "Holographic live beat 🎶", true),
            IgNote("n3", "Marcus", R.drawable.img_profile_avatar_1_1785248623096, "🔥 15 Day Streak with @sophia!", false)
        )
    }

    fun getArFilters(): List<ArFilter> {
        return listOf(
            ArFilter("f1", "Cyber Glow", "AutoAwesome", 0xFF3B82F6, "Electric blue-magenta glow & edge sharpening"),
            ArFilter("f2", "Neon Prism", "FilterDrama", 0xFF06B6D4, "Cyan split prism light flare effect"),
            ArFilter("f3", "Beauty Smooth", "Face", 0xFFF472B6, "Flawless skin smooth & subtle blush glow"),
            ArFilter("f4", "Anime Neon", "AutoAwesome", 0xFFA855F7, "Anime cel-shaded outline & vibrant eyes"),
            ArFilter("f5", "Golden Hour", "WbSunny", 0xFFF59E0B, "Warm cinematic sunset glow & lens flare"),
            ArFilter("f6", "Retro VHS", "CameraRoll", 0xFF8B5CF6, "80s synthwave cassette grain & chromatic aberration"),
            ArFilter("f7", "Matrix Rain", "Code", 0xFF22C55E, "Falling green digital code matrix stream"),
            ArFilter("f8", "Thermal Vision", "Biotech", 0xFFEF4444, "Infrared thermal heat signature map"),
            ArFilter("f9", "Glitch Art", "FlashOn", 0xFFEC4899, "Cyberpunk digital glitch slice distortion")
        )
    }

    fun getUserProfile(): UserProfile {
        return UserProfile()
    }
}
