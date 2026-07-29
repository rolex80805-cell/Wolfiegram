package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Primary & Surface Theme Colors
val DarkBackground = Color(0xFF0B0F19)      // Midnight Black
val DarkSlate = Color(0xFF161B22)           // Dark Slate (Secondary Background)
val DarkSurface = Color(0xFF1F2937)         // Surface Cards
val DarkSurfaceVariant = Color(0xFF111827)  // Deep Surface
val DarkBorder = Color(0x26FFFFFF)          // Subtle Glass Border

// Translucent Frosted Glass Overlays
val GlassWhiteLow = Color(0x0EFFFFFF)       // 5.5% translucent white
val GlassWhiteMedium = Color(0x1AFFFFFF)    // 10% translucent white
val GlassWhiteHigh = Color(0x2AFFFFFF)      // 16% translucent white
val GlassBorderColor = Color(0x33FFFFFF)    // 20% white border
val GlassBorderSubtle = Color(0x1FFFFFFF)   // 12% white border

// Mesh Ambient Orb Glow Colors
val MeshOrbPurple = Color(0x3BA855F7)
val MeshOrbBlue = Color(0x353B82F6)
val MeshOrbCyan = Color(0x2506B6D4)
val MeshOrbPink = Color(0x20A855F7)

// Brand Colors
val ElectricBlue = Color(0xFF3B82F6)        // Primary Accent (#3B82F6)
val NeonCyan = Color(0xFF06B6D4)            // Secondary Accent (#06B6D4)
val SuccessGreen = Color(0xFF22C55E)        // Success (#22C55E - Emerald Green)
val WarningAmber = Color(0xFFF59E0B)        // Warning (#F59E0B)
val ErrorRed = Color(0xFFEF4444)            // Error / Unread (#EF4444 - Bright Red)
val RoyalPurple = Color(0xFFA855F7)         // Premium Highlight (#A855F7 - Royal Purple)

// Legacy Aliases for existing Composable references
val NeonMagenta = ElectricBlue
val NeonPurple = RoyalPurple
val NeonYellow = WarningAmber
val NeonGreen = SuccessGreen

// Typography Text Palette
val TextPrimary = Color(0xFFFFFFFF)         // Primary Text (#FFFFFF)
val TextSecondary = Color(0xFFB8C1CC)       // Secondary Text (#B8C1CC)
val TextMuted = Color(0xFF8B949E)           // Muted Text (#8B949E)

// Premium Gradient Styles
val BlueToCyanGradient = Brush.horizontalGradient(
    colors = listOf(ElectricBlue, NeonCyan)
)

val PurpleToBlueGradient = Brush.horizontalGradient(
    colors = listOf(RoyalPurple, ElectricBlue)
)

val IndigoToVioletGradient = Brush.horizontalGradient(
    colors = listOf(Color(0xFF6366F1), Color(0xFF8B5CF6))
)

val StoryRingGradient = Brush.sweepGradient(
    listOf(RoyalPurple, ElectricBlue, NeonCyan, RoyalPurple)
)

val CardGlassGradient = Brush.verticalGradient(
    colors = listOf(
        Color(0x24FFFFFF),
        Color(0x0AFFFFFF)
    )
)

val GlassOverlayGradient = Brush.verticalGradient(
    colors = listOf(
        Color(0x30FFFFFF),
        Color(0x0CFFFFFF)
    )
)

val HeroBannerGradient = Brush.horizontalGradient(
    colors = listOf(RoyalPurple, ElectricBlue, NeonCyan)
)

val TextHeaderGradient = Brush.horizontalGradient(
    colors = listOf(
        Color(0xFFFFFFFF),
        Color(0x99FFFFFF)
    )
)



