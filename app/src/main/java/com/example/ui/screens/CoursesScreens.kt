package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.MaritimeStrings
import com.example.data.coursesFor
import com.example.model.AppLanguage
import com.example.model.FlagType
import com.example.model.MaritimeCourse
import com.example.ui.components.BackPillButton
import com.example.ui.components.MaritimeCard
import com.example.ui.components.MaritimeFooterCard
import com.example.ui.components.SignalFlag
import com.example.ui.theme.CreamWhite
import com.example.ui.theme.MaritimeTheme
import com.example.ui.theme.SignalBlue
import com.example.ui.theme.SignalBlueDeep
import com.example.ui.theme.SignalRed
import com.example.ui.theme.SignalRedDeep
import com.example.ui.theme.SignalYellow

@Composable
fun CoursesScreen(
    language: AppLanguage,
    strings: MaritimeStrings,
    onOpenCourse: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val courses = coursesFor(language)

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
            Text(
                text = strings.navCourses,
                style = MaterialTheme.typography.headlineMedium,
                color = palette.sea,
            )
            Text(
                text = strings.coursesIntro,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.muted,
            )

            courses.forEach { course ->
                MaritimeCard(
                    onClick = { onOpenCourse(course.id) },
                    modifier = Modifier
                        .alpha(if (course.comingSoon) 0.78f else 1f)
                        .testTag("course_card_${course.id}"),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        SignalFlag(
                            flagType = course.flagType,
                            contentDesc = course.flagDescription,
                            width = 72.dp,
                            height = 48.dp,
                        )
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = "${strings.flagBadgePrefix.split(" ").first()} ${course.flagLetter}".uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.brass,
                                )
                                if (course.comingSoon) {
                                    Surface(
                                        color = palette.goldWash,
                                        shape = RoundedCornerShape(999.dp),
                                        border = BorderStroke(1.dp, palette.brass.copy(alpha = 0.45f)),
                                    ) {
                                        Text(
                                            text = strings.comingSoon,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.brass,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                        )
                                    }
                                }
                            }
                            Text(
                                text = "${strings.courseTitlePrefix} ${course.name}",
                                style = MaterialTheme.typography.titleLarge,
                                color = palette.sea,
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = palette.brass,
                            modifier = Modifier.size(22.dp),
                        )
                    }
                }
            }

            MaritimeFooterCard(strings = strings)
        }
    }
}

@Composable
fun CourseDetailScreen(
    courseId: String,
    language: AppLanguage,
    strings: MaritimeStrings,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val palette = MaritimeTheme.palette
    val course: MaritimeCourse = coursesFor(language).firstOrNull { it.id == courseId }
        ?: coursesFor(language).first()

    val (bannerBrush, fgColor, borderColor, accentColor) = when (course.flagType) {
        FlagType.ALFA -> QuadStyle(
            Brush.linearGradient(listOf(SignalBlue, SignalBlueDeep)),
            CreamWhite,
            CreamWhite.copy(alpha = 0.55f),
            SignalBlue,
        )
        FlagType.BRAVO -> QuadStyle(
            Brush.linearGradient(listOf(SignalRed, SignalRedDeep)),
            CreamWhite,
            CreamWhite.copy(alpha = 0.55f),
            SignalRed,
        )
        FlagType.DELTA -> QuadStyle(
            Brush.linearGradient(listOf(SignalBlue, SignalBlueDeep)),
            SignalYellow,
            SignalYellow.copy(alpha = 0.7f),
            SignalBlue,
        )
        FlagType.ECO -> QuadStyle(
            Brush.verticalGradient(listOf(SignalBlue, SignalRed)),
            CreamWhite,
            CreamWhite.copy(alpha = 0.55f),
            SignalRed,
        )
        FlagType.FOXTROT -> QuadStyle(
            Brush.linearGradient(listOf(Color.White, Color(0xFFF6F2EC))),
            SignalRed,
            SignalRed.copy(alpha = 0.6f),
            SignalRed,
        )
    }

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
                text = strings.backToCourses,
                onClick = onBack,
                testTag = "course_detail_back_button",
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.large)
                    .background(bannerBrush)
                    .border(1.5.dp, borderColor, MaterialTheme.shapes.large)
                    .padding(18.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    SignalFlag(
                        flagType = course.flagType,
                        contentDesc = course.flagDescription,
                        width = 88.dp,
                        height = 58.dp,
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "${strings.flagCoursePrefix} ${course.flagLetter}".uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = fgColor.copy(alpha = 0.85f),
                        )
                        Text(
                            text = "${strings.courseTitlePrefix} ${course.name}",
                            style = MaterialTheme.typography.headlineSmall,
                            color = fgColor,
                        )
                        if (course.comingSoon) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Surface(
                                color = fgColor.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(999.dp),
                                border = BorderStroke(1.dp, fgColor.copy(alpha = 0.45f)),
                            ) {
                                Text(
                                    text = strings.comingSoon,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = fgColor,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                )
                            }
                        }
                    }
                }
            }

            MaritimeCard {
                Text(
                    text = strings.flagMeaningQuestion.format("${course.name}${course.altName}"),
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.sea,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = course.intro,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.ink,
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Signal quote callout matching .csig
                Surface(
                    color = palette.goldWash,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.55f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = strings.flagBadgePrefix.format(course.flagLetter, course.name),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = palette.brass,
                        )
                        Text(
                            text = "«${course.signalQuote}»",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium,
                            color = palette.ink,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = course.extraMeaning,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.ink,
                )
            }

            MaritimeCard {
                Text(
                    text = "${strings.aboutCoursePrefix} ${course.name}",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.sea,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = course.historyNote,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.ink,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = course.trainingNote,
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.muted,
                )
            }

            MaritimeFooterCard(strings = strings)
        }
    }
}

private data class QuadStyle(
    val brush: Brush,
    val fg: Color,
    val border: Color,
    val accent: Color,
)
