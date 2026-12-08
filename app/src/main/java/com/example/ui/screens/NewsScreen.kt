package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.example.R
import com.example.data.MaritimeStrings
import com.example.data.newsPostsFor
import com.example.model.AppLanguage
import com.example.model.NewsChannel
import com.example.model.NewsPost
import com.example.model.NewsTabFilter
import com.example.ui.components.MaritimeCard
import com.example.ui.components.MaritimeFooterCard
import com.example.ui.components.SignalFlag
import com.example.ui.theme.BannerCrimsonEnd
import com.example.ui.theme.CreamWhite
import com.example.ui.theme.MaritimeTheme
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

private data class NewsSubTab(
    val filter: NewsTabFilter,
    val label: String,
    val testTag: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsScreen(
    language: AppLanguage,
    strings: MaritimeStrings,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val allPosts = remember(language, strings) { newsPostsFor(language, strings) }
    val tabs = remember(strings) {
        listOf(
            NewsSubTab(NewsTabFilter.ALL, strings.newsTabAll, "news_tab_all"),
            NewsSubTab(NewsTabFilter.APP_ONLY, strings.newsTabAppOnly, "news_tab_app"),
            NewsSubTab(NewsTabFilter.EVENTS, strings.newsTabEvents, "news_tab_events"),
            NewsSubTab(NewsTabFilter.INSTAGRAM, strings.newsTabInstagram, "news_tab_instagram"),
            NewsSubTab(NewsTabFilter.OTHER_SOCIALS, strings.newsTabOtherSocials, "news_tab_socials"),
        )
    }

    val pagerState = rememberPagerState(initialPage = 0, pageCount = { tabs.size })
    var selectedPost by remember { mutableStateOf<NewsPost?>(null) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 860.dp)
                .fillMaxSize(),
        ) {
            // Top intro + Official social channels bar
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = strings.navNews,
                    style = MaterialTheme.typography.headlineMedium,
                    color = palette.sea,
                )
                Text(
                    text = strings.newsIntro,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.muted,
                )

                Text(
                    text = strings.newsSocialHubTitle.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.brass,
                    modifier = Modifier.padding(top = 4.dp),
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    SocialChannelQuickCard(
                        label = "Instagram",
                        icon = Icons.Filled.PhotoCamera,
                        accent = Color(0xFFD62976),
                        onClick = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/")))
                            }
                        },
                        testTag = "news_social_instagram",
                        modifier = Modifier.weight(1f),
                    )
                    SocialChannelQuickCard(
                        label = "Facebook",
                        icon = Icons.Filled.Public,
                        accent = Color(0xFF1877F2),
                        onClick = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/")))
                            }
                        },
                        testTag = "news_social_facebook",
                        modifier = Modifier.weight(1f),
                    )
                    SocialChannelQuickCard(
                        label = "TikTok",
                        icon = Icons.Filled.PlayCircle,
                        accent = Color(0xFFEE1D52),
                        onClick = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.tiktok.com/")))
                            }
                        },
                        testTag = "news_social_tiktok",
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // Animated horizontal sub-tabs
            ScrollableTabRow(
                selectedTabIndex = pagerState.currentPage,
                containerColor = palette.card.copy(alpha = 0.92f),
                contentColor = palette.sea,
                edgePadding = 16.dp,
                indicator = { tabPositions ->
                    if (pagerState.currentPage < tabPositions.size) {
                        TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[pagerState.currentPage]),
                            height = 3.dp,
                            color = palette.brass,
                        )
                    }
                },
            ) {
                tabs.forEachIndexed { index, tab ->
                    val selected = pagerState.currentPage == index
                    Tab(
                        selected = selected,
                        onClick = {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(index)
                            }
                        },
                        text = {
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                            )
                        },
                        selectedContentColor = palette.sea,
                        unselectedContentColor = palette.muted,
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag(tab.testTag),
                    )
                }
            }

            // Smooth swipeable HorizontalPager with page scale/alpha transitions
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
            ) { pageIndex ->
                val filter = tabs[pageIndex].filter
                val filteredPosts = remember(allPosts, filter) {
                    when (filter) {
                        NewsTabFilter.ALL -> allPosts
                        NewsTabFilter.APP_ONLY -> allPosts.filter { it.channel == NewsChannel.APP_EXCLUSIVE }
                        NewsTabFilter.EVENTS -> allPosts.filter { it.channel == NewsChannel.EVENT }
                        NewsTabFilter.INSTAGRAM -> allPosts.filter { it.channel == NewsChannel.INSTAGRAM }
                        NewsTabFilter.OTHER_SOCIALS -> allPosts.filter {
                            it.channel == NewsChannel.FACEBOOK || it.channel == NewsChannel.TIKTOK
                        }
                    }
                }

                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            val pageOffset = calculatePagerOffset(pagerState, pageIndex).absoluteValue
                            val scale = lerp(0.95f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                            scaleX = scale
                            scaleY = scale
                            alpha = lerp(0.55f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                        },
                ) {
                    items(
                        items = filteredPosts,
                        key = { "${filter.name}_${it.id}" },
                    ) { post ->
                        NewsPostCard(
                            post = post,
                            strings = strings,
                            onSelect = { selectedPost = post },
                            onOpenExternal = { url ->
                                runCatching {
                                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                                }
                            },
                        )
                    }

                    item(key = "news_footer_${filter.name}") {
                        MaritimeFooterCard(strings = strings)
                    }
                }
            }
        }
    }

    // Interactive Post Detail Sheet
    val postToShow = selectedPost
    if (postToShow != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { selectedPost = null },
            sheetState = sheetState,
            containerColor = palette.card,
            contentColor = palette.ink,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                ChannelBadgeRow(post = postToShow)
                Text(
                    text = postToShow.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = palette.sea,
                )
                Text(
                    text = "${postToShow.locationOrHandle} · ${postToShow.dateLabel}",
                    style = MaterialTheme.typography.labelMedium,
                    color = palette.brass,
                )
                if (postToShow.useCoverImage) {
                    Image(
                        painter = painterResource(id = R.drawable.hero_cover),
                        contentDescription = postToShow.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9f)
                            .clip(MaterialTheme.shapes.medium)
                            .border(1.dp, palette.borderSubtle, MaterialTheme.shapes.medium),
                    )
                }
                if (postToShow.flagType != null) {
                    SignalFlag(
                        flagType = postToShow.flagType,
                        contentDesc = postToShow.title,
                        width = 84.dp,
                        height = 56.dp,
                    )
                }
                Text(
                    text = postToShow.fullBody,
                    style = MaterialTheme.typography.bodyLarge,
                    color = palette.ink,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (!postToShow.externalUrl.isNullOrBlank()) {
                        Button(
                            onClick = {
                                runCatching {
                                    context.startActivity(
                                        Intent(Intent.ACTION_VIEW, Uri.parse(postToShow.externalUrl)),
                                    )
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BannerCrimsonEnd,
                                contentColor = CreamWhite,
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("news_sheet_open_external"),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.newsOpenOriginal, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                    OutlinedButton(
                        onClick = { selectedPost = null },
                        border = BorderStroke(1.dp, palette.borderSubtle),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("news_sheet_close"),
                    ) {
                        Text(strings.newsCloseDetail, color = palette.sea)
                    }
                }
            }
        }
    }
}

private fun calculatePagerOffset(pagerState: PagerState, page: Int): Float =
    (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction

@Composable
private fun SocialChannelQuickCard(
    label: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    OutlinedButton(
        onClick = onClick,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = palette.card,
            contentColor = palette.ink,
        ),
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
        modifier = modifier
            .heightIn(min = 48.dp)
            .testTag(testTag),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = accent,
            modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun NewsPostCard(
    post: NewsPost,
    strings: MaritimeStrings,
    onSelect: () -> Unit,
    onOpenExternal: (String) -> Unit,
) {
    val palette = MaritimeTheme.palette
    MaritimeCard(
        onClick = onSelect,
        modifier = Modifier.testTag("news_card_${post.id}"),
    ) {
        ChannelBadgeRow(post = post)
        Spacer(modifier = Modifier.height(10.dp))

        if (post.useCoverImage) {
            Image(
                painter = painterResource(id = R.drawable.hero_cover),
                contentDescription = post.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clip(MaterialTheme.shapes.small)
                    .border(1.dp, palette.borderSubtle, MaterialTheme.shapes.small),
            )
            Spacer(modifier = Modifier.height(10.dp))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (post.flagType != null) {
                SignalFlag(
                    flagType = post.flagType,
                    contentDesc = post.title,
                    width = 64.dp,
                    height = 44.dp,
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = post.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.sea,
                )
                Text(
                    text = post.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.ink,
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = post.locationOrHandle,
                style = MaterialTheme.typography.labelMedium,
                color = palette.muted,
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (!post.externalUrl.isNullOrBlank()) {
                OutlinedButton(
                    onClick = { onOpenExternal(post.externalUrl) },
                    border = BorderStroke(1.dp, palette.brass.copy(alpha = 0.5f)),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("news_open_${post.id}"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                        contentDescription = null,
                        tint = palette.brass,
                        modifier = Modifier.size(16.dp),
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = strings.newsOpenOriginal,
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.sea,
                    )
                }
            } else {
                Text(
                    text = strings.newsReadDetail,
                    style = MaterialTheme.typography.labelLarge,
                    color = palette.brass,
                )
            }
        }
    }
}

@Composable
private fun ChannelBadgeRow(post: NewsPost) {
    val palette = MaritimeTheme.palette
    val (accent, icon) = when (post.channel) {
        NewsChannel.APP_EXCLUSIVE -> palette.brass to Icons.Filled.Campaign
        NewsChannel.EVENT -> palette.sea to Icons.Filled.EventAvailable
        NewsChannel.INSTAGRAM -> Color(0xFFD62976) to Icons.Filled.PhotoCamera
        NewsChannel.FACEBOOK -> Color(0xFF1877F2) to Icons.Filled.Public
        NewsChannel.TIKTOK -> Color(0xFFEE1D52) to Icons.Filled.PlayCircle
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Surface(
            color = accent.copy(alpha = 0.14f),
            shape = RoundedCornerShape(999.dp),
            border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp),
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(14.dp),
                )
                Text(
                    text = post.badgeLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = accent,
                )
            }
        }
        Text(
            text = post.dateLabel,
            style = MaterialTheme.typography.labelSmall,
            color = palette.muted,
        )
    }
}
