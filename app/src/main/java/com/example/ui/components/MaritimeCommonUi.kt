package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.MaritimeStrings
import com.example.model.AppLanguage
import com.example.model.AppThemeMode
import com.example.model.OrgTier
import com.example.model.TimelineEvent
import com.example.ui.theme.BannerCommanderBg
import com.example.ui.theme.BannerCommanderText
import com.example.ui.theme.BannerCrimsonEnd
import com.example.ui.theme.BannerCrimsonStart
import com.example.ui.theme.BannerNavyEnd
import com.example.ui.theme.BannerNavyStart
import com.example.ui.theme.CreamWhite
import com.example.ui.theme.HeaderNavalBlue
import com.example.ui.theme.MaritimeTheme

@Composable
fun MaritimeTopBar(
    title: String,
    subtitle: String?,
    showBack: Boolean,
    themeMode: AppThemeMode,
    language: AppLanguage,
    strings: MaritimeStrings,
    onBackClick: () -> Unit,
    onLogoClick: () -> Unit,
    onToggleTheme: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier,
) {
    var langMenuExpanded by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(HeaderNavalBlue),
    ) {
        Image(
            painter = painterResource(id = R.drawable.header_banner),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .matchParentSize()
                .alpha(0.32f),
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF041430).copy(alpha = 0.55f),
                            HeaderNavalBlue.copy(alpha = 0.72f),
                        ),
                    ),
                ),
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(horizontal = 12.dp, vertical = 10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (showBack) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("top_back_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = strings.backToAbout,
                            tint = CreamWhite,
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onLogoClick)
                        .padding(vertical = 2.dp, horizontal = 4.dp)
                        .testTag("brand_logo_button"),
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFBF5E2))
                            .border(1.5.dp, Color(0xFFE4BD54), CircleShape)
                            .padding(3.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.maritime_logo),
                            contentDescription = "Maritime Team",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit,
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleLarge,
                            color = CreamWhite,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (!subtitle.isNullOrBlank()) {
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFE4BD54),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }

                // Theme toggle button (48dp touch target)
                IconButton(
                    onClick = onToggleTheme,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.14f))
                        .testTag("theme_toggle_button"),
                ) {
                    Icon(
                        imageVector = if (themeMode == AppThemeMode.DARK) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                        contentDescription = if (themeMode == AppThemeMode.DARK) strings.themeLight else strings.themeDark,
                        tint = Color(0xFFE4BD54),
                    )
                }

                // Language selector button + dropdown
                Box {
                    OutlinedButton(
                        onClick = { langMenuExpanded = true },
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.White.copy(alpha = 0.12f),
                            contentColor = CreamWhite,
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("language_selector_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Language,
                            contentDescription = strings.languageLabel,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = language.code.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }

                    DropdownMenu(
                        expanded = langMenuExpanded,
                        onDismissRequest = { langMenuExpanded = false },
                    ) {
                        AppLanguage.entries.forEach { entry ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = entry.nativeLabel,
                                        fontWeight = if (entry == language) FontWeight.Bold else FontWeight.Normal,
                                    )
                                },
                                onClick = {
                                    onSelectLanguage(entry)
                                    langMenuExpanded = false
                                },
                                modifier = Modifier.testTag("lang_option_${entry.code}"),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MaritimeCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val palette = MaritimeTheme.palette
    val cardModifier = if (onClick != null) {
        modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
    } else {
        modifier.fillMaxWidth()
    }
    Surface(
        modifier = cardModifier,
        shape = MaterialTheme.shapes.medium,
        color = palette.card,
        border = BorderStroke(1.dp, palette.borderSubtle),
        shadowElevation = if (palette.isDark) 4.dp else 2.dp,
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            content = content,
        )
    }
}

@Composable
fun BackPillButton(
    text: String,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    OutlinedButton(
        onClick = onClick,
        border = BorderStroke(1.dp, palette.borderSubtle),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = palette.card,
            contentColor = palette.sea,
        ),
        shape = RoundedCornerShape(10.dp),
        modifier = modifier
            .heightIn(min = 48.dp)
            .testTag(testTag),
    ) {
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun SectionHeadBanner(
    eyebrow: String,
    title: String,
    tier: OrgTier,
    badgeText: String? = null,
    italicSubtitle: String? = null,
    modifier: Modifier = Modifier,
) {
    val (brush, fgColor, eyebrowColor, borderColor) = when (tier) {
        OrgTier.TOP -> Quadruple(
            Brush.linearGradient(listOf(BannerCrimsonStart, BannerCrimsonEnd)),
            CreamWhite,
            Color(0xFFF3C66A),
            Color(0xFFC5961B).copy(alpha = 0.45f),
        )
        OrgTier.COMMANDER -> Quadruple(
            Brush.linearGradient(listOf(BannerCommanderBg, Color(0xFFE7CE8A))),
            BannerCommanderText,
            Color(0xFF6B4E08),
            Color(0xFFC5961B).copy(alpha = 0.6f),
        )
        OrgTier.COORDINATOR -> Quadruple(
            Brush.linearGradient(listOf(BannerNavyStart, BannerNavyEnd)),
            CreamWhite,
            Color(0xFFA9D8E8),
            Color(0xFF28558A),
        )
        OrgTier.GROUP -> Quadruple(
            Brush.linearGradient(listOf(BannerNavyStart, BannerNavyEnd)),
            CreamWhite,
            Color(0xFFE4BD54),
            Color(0xFFC5961B).copy(alpha = 0.5f),
        )
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .background(brush)
            .border(1.5.dp, borderColor, MaterialTheme.shapes.large)
            .padding(horizontal = 20.dp, vertical = 20.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = eyebrow.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = eyebrowColor,
            )
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = fgColor,
            )
            if (!italicSubtitle.isNullOrBlank()) {
                Text(
                    text = italicSubtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontStyle = FontStyle.Italic,
                    color = fgColor.copy(alpha = 0.9f),
                )
            }
            if (!badgeText.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    color = fgColor.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(999.dp),
                    border = BorderStroke(1.dp, fgColor.copy(alpha = 0.35f)),
                ) {
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelMedium,
                        color = fgColor,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    )
                }
            }
        }
    }
}

private data class Quadruple<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

@Composable
fun TimelineList(
    events: List<TimelineEvent>,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        events.forEach { event ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(top = 18.dp, end = 12.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(palette.brass)
                            .border(2.dp, palette.card, CircleShape),
                    )
                }
                MaritimeCard(modifier = Modifier.weight(1f)) {
                    Surface(
                        color = palette.goldWash,
                        shape = RoundedCornerShape(999.dp),
                        border = BorderStroke(1.dp, palette.brass.copy(alpha = 0.4f)),
                    ) {
                        Text(
                            text = event.dateLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = palette.brass,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = event.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.sea,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = event.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.ink,
                    )
                }
            }
        }
    }
}

@Composable
fun GalleryPlaceholderGrid(
    title: String,
    subtitle: String,
    labels: List<String>,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = palette.sea,
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = palette.muted,
        )
        Spacer(modifier = Modifier.height(2.dp))
        labels.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                pair.forEach { label ->
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(112.dp),
                        shape = MaterialTheme.shapes.medium,
                        color = palette.card,
                        border = BorderStroke(1.dp, palette.brass.copy(alpha = 0.42f)),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CameraAlt,
                                contentDescription = label,
                                tint = palette.brass,
                                modifier = Modifier.size(26.dp),
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.muted,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun MaritimeFooterCard(
    strings: MaritimeStrings,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        HorizontalDivider(color = palette.borderSubtle)
        Spacer(modifier = Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(Color(0xFFFBF5E2))
                .border(1.5.dp, palette.brass, CircleShape)
                .padding(4.dp),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(id = R.drawable.maritime_logo),
                contentDescription = "Maritime Team",
                modifier = Modifier.fillMaxSize(),
            )
        }
        Text(
            text = "Maritime Team",
            style = MaterialTheme.typography.titleLarge,
            color = palette.sea,
        )
        Text(
            text = strings.footerMotto,
            style = MaterialTheme.typography.bodyMedium,
            fontStyle = FontStyle.Italic,
            color = palette.brass,
            textAlign = TextAlign.Center,
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            SocialChipButton("Facebook", "https://www.facebook.com/", context, "footer_social_facebook")
            SocialChipButton("Instagram", "https://www.instagram.com/", context, "footer_social_instagram")
            SocialChipButton("TikTok", "https://www.tiktok.com/", context, "footer_social_tiktok")
        }
        Text(
            text = "${strings.footerLocation} · ${strings.footerBadge}",
            style = MaterialTheme.typography.bodySmall,
            color = palette.muted,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
fun SocialChipButton(
    label: String,
    url: String,
    context: Context,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    OutlinedButton(
        onClick = {
            runCatching {
                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
            }
        },
        border = BorderStroke(1.dp, palette.borderSubtle),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = palette.card,
            contentColor = palette.ink,
        ),
        shape = RoundedCornerShape(999.dp),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
        modifier = modifier
            .heightIn(min = 48.dp)
            .testTag(testTag),
    ) {
        Text(text = label, style = MaterialTheme.typography.labelLarge)
    }
}
