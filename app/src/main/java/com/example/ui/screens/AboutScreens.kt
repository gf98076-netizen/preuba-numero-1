package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.MaritimeStrings
import com.example.data.aboutPillarsFor
import com.example.data.galleryLabelsFor
import com.example.data.orgHistoryFor
import com.example.model.AboutPillarId
import com.example.model.AppLanguage
import com.example.model.OrgTier
import com.example.ui.components.BackPillButton
import com.example.ui.components.GalleryPlaceholderGrid
import com.example.ui.components.MaritimeCard
import com.example.ui.components.MaritimeFooterCard
import com.example.ui.components.SectionHeadBanner
import com.example.ui.components.TimelineList
import com.example.ui.theme.MaritimeTheme

@Composable
fun AboutScreen(
    language: AppLanguage,
    strings: MaritimeStrings,
    onOpenPillar: (AboutPillarId) -> Unit,
    onOpenOrgChart: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val pillars = aboutPillarsFor(language)
    val historyEvents = orgHistoryFor(language)
    val galleryLabels = galleryLabelsFor(language)

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 860.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = strings.navAbout,
                style = MaterialTheme.typography.headlineMedium,
                color = palette.sea,
            )
            Text(
                text = strings.aboutIntro,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.muted,
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clip(MaterialTheme.shapes.large)
                    .border(1.5.dp, palette.brass.copy(alpha = 0.5f), MaterialTheme.shapes.large),
            ) {
                Image(
                    painter = painterResource(id = R.drawable.hero_cover),
                    contentDescription = strings.heroCoverCd,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
            }

            pillars.forEach { pillar ->
                MaritimeCard(
                    onClick = { onOpenPillar(pillar.id) },
                    modifier = Modifier.testTag("about_card_${pillar.id.name.lowercase()}"),
                ) {
                    Text(
                        text = pillar.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.sea,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = pillar.summary,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.ink,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = strings.readMore,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = palette.brass,
                    )
                }
            }

            MaritimeCard(
                onClick = onOpenOrgChart,
                modifier = Modifier.testTag("about_card_orgchart"),
            ) {
                Text(
                    text = strings.navOrgChart,
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.sea,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = strings.orgDesc,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.ink,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = strings.readMore,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = palette.brass,
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = strings.ourHistoryTitle,
                style = MaterialTheme.typography.headlineSmall,
                color = palette.sea,
            )
            Text(
                text = strings.ourHistoryDesc,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.muted,
            )
            TimelineList(events = historyEvents)

            Spacer(modifier = Modifier.height(8.dp))
            GalleryPlaceholderGrid(
                title = strings.galleryTitle,
                subtitle = strings.galleryDesc,
                labels = galleryLabels,
            )

            MaritimeFooterCard(strings = strings)
        }
    }
}

@Composable
fun AboutDetailScreen(
    pillarId: AboutPillarId,
    language: AppLanguage,
    strings: MaritimeStrings,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val pillar = aboutPillarsFor(language).first { it.id == pillarId }
    val galleryLabels = galleryLabelsFor(language)

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 860.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            BackPillButton(
                text = strings.backToAbout,
                onClick = onBack,
                testTag = "about_detail_back_button",
            )

            SectionHeadBanner(
                eyebrow = "Maritime Team",
                title = pillar.title,
                tier = OrgTier.COMMANDER,
            )

            Text(
                text = pillar.summary,
                style = MaterialTheme.typography.titleMedium,
                color = palette.ink,
            )

            pillar.cards.forEach { card ->
                MaritimeCard {
                    Text(
                        text = card.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.sea,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = card.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.ink,
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            GalleryPlaceholderGrid(
                title = strings.galleryTitle,
                subtitle = strings.galleryDesc,
                labels = galleryLabels,
            )

            MaritimeFooterCard(strings = strings)
        }
    }
}
