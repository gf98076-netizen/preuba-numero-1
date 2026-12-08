package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.MaritimeStrings
import com.example.data.historyErasFor
import com.example.data.historyHighlightsFor
import com.example.data.umcInfoCardsFor
import com.example.data.umcTimelineFor
import com.example.model.AppLanguage
import com.example.model.OrgTier
import com.example.model.TimelineEvent
import com.example.ui.components.MaritimeCard
import com.example.ui.components.MaritimeFooterCard
import com.example.ui.components.SectionHeadBanner
import com.example.ui.theme.MaritimeTheme
import kotlinx.coroutines.launch

@Composable
fun HistoryScreen(
    language: AppLanguage,
    strings: MaritimeStrings,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val highlights = historyHighlightsFor(language)
    val eras = historyErasFor(language)
    val umcCards = umcInfoCardsFor(language)
    val umcTimeline = umcTimelineFor(language)

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var selectedChipId by remember { mutableStateOf(eras.firstOrNull()?.id ?: "era-1") }

    // Precompute target item indices in LazyColumn for accurate chip smooth scrolling
    val eraStartIndexMap = remember(eras, highlights) {
        val map = mutableMapOf<String, Int>()
        // Index 0 = Header + Chips
        // Index 1 = Highlights row
        var currentIndex = 2
        eras.forEach { era ->
            map[era.id] = currentIndex
            currentIndex += 1 + era.events.size
        }
        map["umc"] = currentIndex
        map
    }

    val chipItems = remember(eras) {
        eras.map { it.id to it.title } + ("umc" to "UMC")
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .widthIn(max = 860.dp)
                .fillMaxWidth(),
        ) {
            item(key = "history_header") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = strings.historyTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        color = palette.sea,
                    )
                    Text(
                        text = strings.historyIntro,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.muted,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        itemsIndexed(chipItems) { _, (id, title) ->
                            val selected = selectedChipId == id
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    selectedChipId = id
                                    val target = eraStartIndexMap[id] ?: 0
                                    coroutineScope.launch {
                                        listState.animateScrollToItem(target)
                                    }
                                },
                                label = { Text(title, style = MaterialTheme.typography.labelMedium) },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = palette.card,
                                    labelColor = palette.ink,
                                    selectedContainerColor = palette.sea,
                                    selectedLabelColor = if (palette.isDark) palette.background else palette.card,
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = palette.borderSubtle,
                                    selectedBorderColor = palette.brass,
                                ),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("history_chip_$id"),
                            )
                        }
                    }
                }
            }

            item(key = "history_highlights") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    highlights.forEach { card ->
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
                }
            }

            eras.forEach { era ->
                item(key = "era_hdr_${era.id}") {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = era.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = palette.sea,
                    )
                }
                itemsIndexed(
                    items = era.events,
                    key = { idx, ev -> "${era.id}_${idx}_${ev.dateLabel}" },
                ) { _, event ->
                    TimelineItemRow(event = event)
                }
            }

            item(key = "umc_spotlight") {
                Spacer(modifier = Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    SectionHeadBanner(
                        eyebrow = strings.umcEyebrow,
                        title = strings.umcTitle,
                        italicSubtitle = strings.umcMotto,
                        tier = OrgTier.TOP,
                    )
                    Text(
                        text = strings.umcLead,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.ink,
                    )
                    umcCards.forEach { item ->
                        MaritimeCard {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.sea,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.ink,
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.umcTimelineTitle,
                        style = MaterialTheme.typography.headlineSmall,
                        color = palette.sea,
                    )
                }
            }

            itemsIndexed(
                items = umcTimeline,
                key = { idx, ev -> "umc_${idx}_${ev.dateLabel}" },
            ) { _, event ->
                TimelineItemRow(event = event)
            }

            item(key = "history_footer") {
                MaritimeFooterCard(strings = strings)
            }
        }
    }
}

@Composable
private fun TimelineItemRow(event: TimelineEvent) {
    val palette = MaritimeTheme.palette
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        Surface(
            modifier = Modifier
                .padding(top = 18.dp, end = 12.dp)
                .size(12.dp),
            shape = CircleShape,
            color = palette.brass,
            border = BorderStroke(2.dp, palette.card),
        ) {}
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
