package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.MaritimeStrings
import com.example.data.orgMembersFor
import com.example.model.AppLanguage
import com.example.model.OrgMember
import com.example.model.OrgTier
import com.example.ui.components.BackPillButton
import com.example.ui.components.MaritimeCard
import com.example.ui.components.MaritimeFooterCard
import com.example.ui.components.SectionHeadBanner
import com.example.ui.theme.BannerCommanderBg
import com.example.ui.theme.BannerCommanderText
import com.example.ui.theme.BannerCrimsonEnd
import com.example.ui.theme.BannerNavyStart
import com.example.ui.theme.CreamWhite
import com.example.ui.theme.MaritimeTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OrgChartScreen(
    language: AppLanguage,
    strings: MaritimeStrings,
    onOpenProfile: (String) -> Unit,
    onOpenGrouping: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val members = orgMembersFor(language)
    val presidency = members.first { it.id == "presidencia" }
    val vicePresidency = members.first { it.id == "vicepresidencia" }
    val commanders = members.filter { it.tier == OrgTier.COMMANDER }
    val coordinators = members.filter { it.tier == OrgTier.COORDINATOR }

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
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = strings.navOrgChart,
                    style = MaterialTheme.typography.headlineMedium,
                    color = palette.sea,
                )
                Text(
                    text = strings.orgIntro,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.muted,
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            // Tier 1: Presidencia
            OrgNodeButton(
                label = presidency.roleTitle,
                tier = OrgTier.TOP,
                onClick = { onOpenProfile(presidency.id) },
                testTag = "org_node_presidencia",
            )
            OrgStem()

            // Tier 2: Vicepresidencia
            OrgNodeButton(
                label = vicePresidency.roleTitle,
                tier = OrgTier.TOP,
                onClick = { onOpenProfile(vicePresidency.id) },
                testTag = "org_node_vicepresidencia",
            )
            OrgStem()

            // Tier 3: Agrupación
            OrgNodeButton(
                label = strings.groupingTitle,
                tier = OrgTier.GROUP,
                onClick = onOpenGrouping,
                testTag = "org_node_agrupacion",
            )
            OrgStem()

            // Tier 4: Commanders
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                commanders.forEach { cmd ->
                    OrgNodeButton(
                        label = cmd.roleTitle,
                        tier = OrgTier.COMMANDER,
                        onClick = { onOpenProfile(cmd.id) },
                        testTag = "org_node_${cmd.id}",
                    )
                }
            }
            OrgStem()

            // Tier 5: Coordinators
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                coordinators.forEach { coord ->
                    OrgNodeButton(
                        label = coord.roleTitle,
                        tier = OrgTier.COORDINATOR,
                        onClick = { onOpenProfile(coord.id) },
                        testTag = "org_node_${coord.id}",
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            MaritimeFooterCard(strings = strings)
        }
    }
}

@Composable
private fun OrgStem() {
    val palette = MaritimeTheme.palette
    Box(
        modifier = Modifier
            .width(2.5.dp)
            .height(22.dp)
            .background(palette.brass.copy(alpha = 0.65f)),
    )
}

@Composable
private fun OrgNodeButton(
    label: String,
    tier: OrgTier,
    onClick: () -> Unit,
    testTag: String,
) {
    val palette = MaritimeTheme.palette
    val (bg, fg, borderColor) = when (tier) {
        OrgTier.TOP -> Triple(BannerCrimsonEnd, CreamWhite, palette.brass)
        OrgTier.GROUP -> Triple(palette.card, palette.sea, palette.brass)
        OrgTier.COMMANDER -> Triple(BannerCommanderBg, BannerCommanderText, palette.brass)
        OrgTier.COORDINATOR -> Triple(BannerNavyStart, CreamWhite, Color(0xFF4773A8))
    }

    Surface(
        modifier = Modifier
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(12.dp),
        color = bg,
        border = BorderStroke(1.5.dp, borderColor),
        shadowElevation = 3.dp,
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = fg,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
fun GroupingScreen(
    language: AppLanguage,
    strings: MaritimeStrings,
    onBack: () -> Unit,
    onOpenProfile: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val commanders = orgMembersFor(language).filter { it.tier == OrgTier.COMMANDER }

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
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            BackPillButton(
                text = strings.backToOrg,
                onClick = onBack,
                testTag = "grouping_back_button",
            )
            Text(
                text = strings.groupingTitle,
                style = MaterialTheme.typography.headlineMedium,
                color = palette.sea,
            )
            Text(
                text = strings.groupingDesc,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.muted,
            )

            commanders.forEach { cmd ->
                MaritimeCard(
                    onClick = { onOpenProfile(cmd.id) },
                    modifier = Modifier.testTag("grouping_card_${cmd.id}"),
                ) {
                    Text(
                        text = cmd.roleTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.sea,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.viewProfile,
                        style = MaterialTheme.typography.labelLarge,
                        color = palette.brass,
                    )
                }
            }

            MaritimeFooterCard(strings = strings)
        }
    }
}

@Composable
fun OrgProfileScreen(
    memberId: String,
    language: AppLanguage,
    strings: MaritimeStrings,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val member: OrgMember = orgMembersFor(language).firstOrNull { it.id == memberId }
        ?: orgMembersFor(language).first()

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
                text = strings.backToOrg,
                onClick = onBack,
                testTag = "profile_back_button",
            )

            SectionHeadBanner(
                eyebrow = member.roleTitle,
                title = "${member.rankLabel} ${member.personName}",
                tier = member.tier,
                badgeText = member.period,
            )

            MaritimeCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        modifier = Modifier.size(96.dp),
                        shape = RoundedCornerShape(14.dp),
                        color = palette.seaWash,
                        border = BorderStroke(1.dp, palette.brass.copy(alpha = 0.45f)),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Person,
                                contentDescription = strings.photoPendingCd,
                                tint = palette.sea.copy(alpha = 0.65f),
                                modifier = Modifier.size(56.dp),
                            )
                        }
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = member.bio,
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.ink,
                        )
                    }
                }
            }

            MaritimeCard {
                Text(
                    text = strings.roleInOrgHeading,
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.sea,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = member.roleInOrg,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.ink,
                )
            }

            MaritimeFooterCard(strings = strings)
        }
    }
}
