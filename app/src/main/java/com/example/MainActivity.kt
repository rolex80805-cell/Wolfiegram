package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.ui.components.NovaBottomBar
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CameraScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.CreatorStudioScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.FeedScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReelsScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.NovaTheme
import com.example.ui.viewmodel.NovaTab
import com.example.ui.viewmodel.NovaViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: NovaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NovaTheme {
                NovaMainApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun NovaMainApp(viewModel: NovaViewModel) {
    val currentTab by viewModel.currentTab.collectAsState()
    val authState by viewModel.authState.collectAsState()

    if (!authState.isLoggedIn) {
        AuthScreen(onLoginSuccess = { viewModel.toggleLoginState() })
        return
    }

    Scaffold(
        bottomBar = {
            // Hide bottom bar on full screen studio or settings
            if (currentTab != NovaTab.CREATOR_STUDIO && currentTab != NovaTab.SETTINGS) {
                NovaBottomBar(
                    currentTab = currentTab,
                    onTabSelected = { viewModel.setTab(it) }
                )
            }
        },
        containerColor = DarkBackground,
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBackground)
                .padding(innerPadding)
        ) {
            AnimatedContent(
                targetState = currentTab,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "tab_animation"
            ) { tab ->
                when (tab) {
                    NovaTab.FEED -> FeedScreen(
                        viewModel = viewModel,
                        onOpenChat = { viewModel.setTab(NovaTab.CHAT) }
                    )
                    NovaTab.EXPLORE -> ExploreScreen(viewModel = viewModel)
                    NovaTab.CAMERA -> CameraScreen(viewModel = viewModel)
                    NovaTab.REELS -> ReelsScreen(viewModel = viewModel)
                    NovaTab.CHAT -> ChatScreen(viewModel = viewModel)
                    NovaTab.PROFILE -> ProfileScreen(
                        viewModel = viewModel,
                        onOpenCreatorStudio = { viewModel.setTab(NovaTab.CREATOR_STUDIO) },
                        onOpenSettings = { viewModel.setTab(NovaTab.SETTINGS) }
                    )
                    NovaTab.CREATOR_STUDIO -> CreatorStudioScreen(
                        onBackClick = { viewModel.setTab(NovaTab.PROFILE) }
                    )
                    NovaTab.SETTINGS -> SettingsScreen(
                        viewModel = viewModel,
                        onBackClick = { viewModel.setTab(NovaTab.PROFILE) },
                        onLogoutClick = { viewModel.toggleLoginState() }
                    )
                }
            }
        }
    }
}
