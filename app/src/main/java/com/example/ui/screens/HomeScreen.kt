package com.example.ui.screens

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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Anchor
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.MaritimeStrings
import com.example.ui.components.MaritimeCard
import com.example.ui.components.MaritimeFooterCard
import com.example.ui.components.SocialChipButton
import com.example.ui.theme.BannerCrimsonEnd
import com.example.ui.theme.CreamWhite
import com.example.ui.theme.MaritimeTheme

private data class ExploreTile(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val route: String,
    val testTag: String,
)

@Composable
fun HomeScreen(
    strings: MaritimeStrings,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val exploreItems = listOf(
        ExploreTile(strings.navNews, strings.newsDesc, Icons.Filled.Newspaper, "noticias", "home_explore_news"),
        ExploreTile(strings.navAbout, strings.aboutDesc, Icons.Filled.Anchor, "nosotros", "home_explore_about"),
        ExploreTile(strings.navOrgChart, strings.orgDesc, Icons.Filled.AccountTree, "organigrama", "home_explore_org"),
        ExploreTile(strings.navHistory, strings.historyDesc, Icons.Filled.HistoryEdu, "historia", "home_explore_history"),
        ExploreTile(strings.navCourses, strings.coursesDesc, Icons.Filled.Flag, "cursos", "home_explore_courses"),
        ExploreTile(strings.navMembers, strings.membersDesc, Icons.Filled.Badge, "miembros", "home_explore_members"),
        ExploreTile(strings.navAdmission, strings.admissionDesc, Icons.Filled.HowToReg, "admision", "home_explore_admission"),
        ExploreTile("UMC", strings.umcExploreDesc, Icons.Filled.School, "historia", "home_explore_umc"),
    )

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 860.dp)
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // Cover banner artwork
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
                    .clip(MaterialTheme.shapes.extraLarge)
                    .border(1.5.dp, palette.brass.copy(alpha = 0.55f), MaterialTheme.shapes.extraLarge),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.hero_cover),
                    contentDescription = strings.heroCoverCd,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color(0xFF0A1624).copy(alpha = 0.58f),
                                ),
                            ),
                        ),
                )
                Surface(
                    color = Color(0xFF0A1624).copy(alpha = 0.72f),
                    shape = RoundedCornerShape(999.dp),
                    border = BorderStroke(1.dp, palette.brass.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Explore,
                            contentDescription = null,
                            tint = Color(0xFFE4BD54),
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = "MARITIME TEAM · SINCE 2019",
                            style = MaterialTheme.typography.labelSmall,
                            color = CreamWhite,
                        )
                    }
                }
            }

            // Intro card with Eyebrow, Motto, Description, and CTAs
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = strings.heroEyebrow.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.brass,
                )
                Text(
                    text = strings.heroMotto,
                    style = MaterialTheme.typography.displaySmall,
                    color = palette.sea,
                )
                Text(
                    text = strings.heroDesc,
                    style = MaterialTheme.typography.bodyLarge,
                    color = palette.ink,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = { onNavigate("admision") },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BannerCrimsonEnd,
                            contentColor = CreamWhite,
                        ),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("home_cta_admission"),
                    ) {
                        Text(
                            text = strings.applyCta,
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    OutlinedButton(
                        onClick = { onNavigate("miembros") },
                        border = BorderStroke(1.2.dp, palette.sea.copy(alpha = 0.55f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = palette.card,
                            contentColor = palette.sea,
                        ),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("home_cta_members"),
                    ) {
                        Text(
                            text = strings.memberAccessCta,
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }

            // Explore section
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.exploreTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    color = palette.sea,
                )
                Text(
                    text = strings.exploreDesc,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.muted,
                )
                Spacer(modifier = Modifier.height(4.dp))

                exploreItems.chunked(2).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        rowItems.forEach { item ->
                            MaritimeCard(
                                onClick = { onNavigate(item.route) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag(item.testTag),
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Surface(
                                        color = palette.goldWash,
                                        shape = RoundedCornerShape(10.dp),
                                        border = BorderStroke(1.dp, palette.brass.copy(alpha = 0.35f)),
                                    ) {
                                        Icon(
                                            imageVector = item.icon,
                                            contentDescription = null,
                                            tint = palette.brass,
                                            modifier = Modifier
                                                .padding(8.dp)
                                                .size(20.dp),
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = null,
                                        tint = palette.brass,
                                        modifier = Modifier.size(18.dp),
                                    )
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = palette.sea,
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = item.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.muted,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }
            }

            // Social media card
            MaritimeCard {
                Text(
                    text = strings.socialTitle,
                    style = MaterialTheme.typography.headlineSmall,
                    color = palette.sea,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = strings.socialDesc,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.muted,
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    SocialChipButton("Facebook", "https://www.facebook.com/", context, "home_social_facebook")
                    SocialChipButton("Instagram", "https://www.instagram.com/", context, "home_social_instagram")
                    SocialChipButton("TikTok", "https://www.tiktok.com/", context, "home_social_tiktok")
                }
            }

            MaritimeFooterCard(strings = strings)
        }
    }
}
