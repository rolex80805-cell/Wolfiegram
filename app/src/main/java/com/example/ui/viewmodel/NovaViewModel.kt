package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.ai.GeminiClient
import com.example.data.local.NovaDatabase
import com.example.data.model.ArFilter
import com.example.data.model.ChatMessage
import com.example.data.model.ChatThread
import com.example.data.model.IgNote
import com.example.data.model.Post
import com.example.data.model.Reel
import com.example.data.model.Story
import com.example.data.model.UserProfile
import com.example.data.repository.NovaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class NovaTab {
    FEED,
    EXPLORE,
    CAMERA,
    REELS,
    CHAT,
    PROFILE,
    CREATOR_STUDIO,
    SETTINGS
}

data class AuthState(
    val isLoggedIn: Boolean = true,
    val isTwoFactorEnabled: Boolean = false,
    val userEmail: String = "alex.vortex@nova.app",
    val loginProvider: String = "Google Auth"
)

class NovaViewModel(application: Application) : AndroidViewModel(application) {

    private val db = Room.databaseBuilder(
        application,
        NovaDatabase::class.java,
        "nova_social_db"
    ).fallbackToDestructiveMigration().build()

    private val repository = NovaRepository(db.novaDao())

    // App Navigation & UI State
    private val _currentTab = MutableStateFlow(NovaTab.FEED)
    val currentTab: StateFlow<NovaTab> = _currentTab.asStateFlow()

    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    // Posts, Stories, Reels
    private val _posts = MutableStateFlow(repository.getInitialPosts())
    val posts: StateFlow<List<Post>> = _posts.asStateFlow()

    private val _stories = MutableStateFlow(repository.getInitialStories())
    val stories: StateFlow<List<Story>> = _stories.asStateFlow()

    private val _reels = MutableStateFlow(repository.getInitialReels())
    val reels: StateFlow<List<Reel>> = _reels.asStateFlow()

    // Active Story Viewer
    private val _activeStoryIndex = MutableStateFlow<Int?>(null)
    val activeStoryIndex: StateFlow<Int?> = _activeStoryIndex.asStateFlow()

    // Room DB Saved Posts
    val savedPosts: StateFlow<List<Post>> = repository.savedPosts.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // IG Direct Chat Threads & Notes
    private val _chatThreads = MutableStateFlow(repository.getInitialChatThreads())
    val chatThreads: StateFlow<List<ChatThread>> = _chatThreads.asStateFlow()

    private val _activeChatThread = MutableStateFlow<ChatThread?>(null)
    val activeChatThread: StateFlow<ChatThread?> = _activeChatThread.asStateFlow()

    private val _igNotes = MutableStateFlow(repository.getInitialIgNotes())
    val igNotes: StateFlow<List<IgNote>> = _igNotes.asStateFlow()

    // Snap Story Streak Message Toast
    private val _streakToastMessage = MutableStateFlow<String?>(null)
    val streakToastMessage: StateFlow<String?> = _streakToastMessage.asStateFlow()

    // Chat
    private val _chatMessages = MutableStateFlow(repository.getInitialChatMessages())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    // Room DB Chat Messages
    val roomChatMessages: StateFlow<List<ChatMessage>> = repository.localChatMessages.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // User Profile
    private val _userProfile = MutableStateFlow(repository.getUserProfile())
    val userProfile: StateFlow<UserProfile> = _userProfile.asStateFlow()

    // Camera & AR Filters
    val arFilters = repository.getArFilters()
    private val _selectedFilter = MutableStateFlow(arFilters.first())
    val selectedFilter: StateFlow<ArFilter> = _selectedFilter.asStateFlow()

    private val _isFrontCamera = MutableStateFlow(true)
    val isFrontCamera: StateFlow<Boolean> = _isFrontCamera.asStateFlow()

    private val _isFlashOn = MutableStateFlow(false)
    val isFlashOn: StateFlow<Boolean> = _isFlashOn.asStateFlow()

    // AI Features State
    private val _aiCaptionPrompt = MutableStateFlow("")
    val aiCaptionPrompt: StateFlow<String> = _aiCaptionPrompt.asStateFlow()

    private val _generatedAiText = MutableStateFlow("")
    val generatedAiText: StateFlow<String> = _generatedAiText.asStateFlow()

    private val _isAiGenerating = MutableStateFlow(false)
    val isAiGenerating: StateFlow<Boolean> = _isAiGenerating.asStateFlow()

    // Post creation dialog
    private val _showCreatePostDialog = MutableStateFlow(false)
    val showCreatePostDialog: StateFlow<Boolean> = _showCreatePostDialog.asStateFlow()

    // Search / Explore State
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun selectChatThread(thread: ChatThread?) {
        _activeChatThread.value = thread
        if (thread != null) {
            // Mark thread as read
            _chatThreads.value = _chatThreads.value.map {
                if (it.id == thread.id) it.copy(unreadCount = 0) else it
            }
        }
    }

    fun dismissStreakToast() {
        _streakToastMessage.value = null
    }

    fun postStorySnap(storyImageRes: Int, caption: String, filterName: String) {
        val currentStreak = _userProfile.value.streakDays
        val updatedStreak = currentStreak + 1

        _userProfile.value = _userProfile.value.copy(
            streakDays = updatedStreak,
            isStreakMaintainedToday = true
        )

        val newStory = Story(
            id = "s_${System.currentTimeMillis()}",
            authorName = "Your Story",
            authorAvatarRes = _userProfile.value.profileImageRes,
            storyImageRes = storyImageRes,
            hasUnseenStory = false,
            timestampAgo = "Just now",
            streakDays = updatedStreak,
            isStreakActive = true,
            pollQuestion = if (caption.isNotBlank()) caption else "Snap Story ✨",
            musicTrack = "$filterName Lens"
        )

        // Replace or prepend user story
        val remainingStories = _stories.value.filter { it.authorName != "Your Story" }
        _stories.value = listOf(newStory) + remainingStories

        _streakToastMessage.value = "🔥 Story Streak Maintained! You're on a $updatedStreak Day Streak!"
    }

    fun sendDirectSnap(recipientName: String, snapImageRes: Int, snapCaption: String) {
        val newMsg = ChatMessage(
            id = "snap_${System.currentTimeMillis()}",
            senderId = "user",
            senderName = "You",
            text = if (snapCaption.isNotBlank()) "Sent a Snap: \"$snapCaption\" 📸" else "Sent a Snap 📸",
            time = "Just now",
            isFromMe = true,
            snapImageRes = snapImageRes,
            isSnap = true,
            snapCaption = snapCaption.ifBlank { null }
        )
        _chatMessages.value = _chatMessages.value + newMsg

        _streakToastMessage.value = "⚡ Snap Sent to $recipientName!"
    }

    fun setTab(tab: NovaTab) {
        _currentTab.value = tab
    }

    fun toggleLikePost(postId: String) {
        _posts.value = _posts.value.map { post ->
            if (post.id == postId) {
                val newLiked = !post.isLiked
                val newCount = if (newLiked) post.likeCount + 1 else post.likeCount - 1
                post.copy(isLiked = newLiked, likeCount = newCount)
            } else post
        }
    }

    fun toggleSavePost(post: Post) {
        val updatedPost = post.copy(isSaved = !post.isSaved)
        _posts.value = _posts.value.map { if (it.id == post.id) updatedPost else it }

        viewModelScope.launch {
            if (updatedPost.isSaved) {
                repository.savePost(updatedPost)
            } else {
                repository.removeSavedPost(post.id)
            }
        }
    }

    fun toggleLikeReel(reelId: String) {
        _reels.value = _reels.value.map { reel ->
            if (reel.id == reelId) {
                val newLiked = !reel.isLiked
                val newCount = if (newLiked) reel.likesCount + 1 else reel.likesCount - 1
                reel.copy(isLiked = newLiked, likesCount = newCount)
            } else reel
        }
    }

    fun openStoryViewer(index: Int) {
        _activeStoryIndex.value = index
    }

    fun closeStoryViewer() {
        _activeStoryIndex.value = null
    }

    fun selectArFilter(filter: ArFilter) {
        _selectedFilter.value = filter
    }

    fun toggleCameraFacing() {
        _isFrontCamera.value = !_isFrontCamera.value
    }

    fun toggleFlash() {
        _isFlashOn.value = !_isFlashOn.value
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setShowCreatePostDialog(show: Boolean) {
        _showCreatePostDialog.value = show
    }

    fun sendChatMessage(text: String) {
        if (text.isBlank()) return
        val newMsg = ChatMessage(
            id = "c_${System.currentTimeMillis()}",
            senderId = "user",
            senderName = "You",
            text = text,
            time = "Just now",
            isFromMe = true
        )
        _chatMessages.value = _chatMessages.value + newMsg

        viewModelScope.launch {
            repository.insertChatMessage(newMsg)
        }

        // Trigger Aura AI response if chatting with AI or mentioning @aura
        if (text.contains("@aura", ignoreCase = true) || _chatMessages.value.size < 5) {
            generateAiChatReply(text)
        }
    }

    private fun generateAiChatReply(userPrompt: String) {
        viewModelScope.launch {
            val aiResponse = GeminiClient.generateText(
                prompt = userPrompt,
                systemPrompt = "You are Aura AI, a friendly social assistant inside Nova app. Keep replies concise, creative, and playful with emojis."
            )
            val aiMsg = ChatMessage(
                id = "ai_${System.currentTimeMillis()}",
                senderId = "aura_ai",
                senderName = "Aura AI Assistant 🤖",
                text = aiResponse,
                time = "Just now",
                isFromMe = false,
                isAiAssistant = true
            )
            _chatMessages.value = _chatMessages.value + aiMsg
            repository.insertChatMessage(aiMsg)
        }
    }

    fun generateAiCaption(topic: String) {
        _isAiGenerating.value = true
        viewModelScope.launch {
            val caption = GeminiClient.generateText(
                prompt = "Write a vibrant social media caption and 4 trending hashtags for topic: $topic",
                systemPrompt = "You are an AI social media caption expert. Return a stylish caption with relevant hashtags."
            )
            _generatedAiText.value = caption
            _isAiGenerating.value = false
        }
    }

    fun createNewPost(caption: String, location: String?) {
        val newPost = Post(
            id = "p_${System.currentTimeMillis()}",
            authorName = _userProfile.value.displayName,
            authorHandle = "@" + _userProfile.value.username,
            authorAvatarRes = _userProfile.value.profileImageRes,
            postImageRes = com.example.R.drawable.img_post_feed_1_1785248663003,
            caption = caption,
            location = location ?: "Nova Cyber Studio",
            likeCount = 1,
            commentCount = 0,
            isLiked = true,
            timeAgo = "Just now"
        )
        _posts.value = listOf(newPost) + _posts.value
        _showCreatePostDialog.value = false
    }

    fun toggleVerifiedSubscription() {
        _userProfile.value = _userProfile.value.copy(
            isSubscribedVerified = !_userProfile.value.isSubscribedVerified
        )
    }

    fun toggleCreatorMode() {
        _userProfile.value = _userProfile.value.copy(
            isCreatorAccount = !_userProfile.value.isCreatorAccount
        )
    }

    fun toggleLoginState() {
        _authState.value = _authState.value.copy(
            isLoggedIn = !_authState.value.isLoggedIn
        )
    }
}
