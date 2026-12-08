package com.example.model

enum class AppThemeMode(val storageKey: String) {
    DARK("dark"),
    LIGHT("light");

    companion object {
        fun fromKey(key: String?): AppThemeMode =
            entries.firstOrNull { it.storageKey == key } ?: DARK
    }
}

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val isRtl: Boolean = false,
) {
    ES("es", "Español"),
    EN("en", "English"),
    FR("fr", "Français"),
    ZH("zh", "中文"),
    AR("ar", "العربية", isRtl = true);

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ES
    }
}

enum class OrgTier {
    TOP,
    GROUP,
    COMMANDER,
    COORDINATOR,
}

data class OrgMember(
    val id: String,
    val roleTitle: String,
    val rankLabel: String,
    val personName: String,
    val period: String? = null,
    val bio: String,
    val roleInOrg: String,
    val tier: OrgTier,
)

enum class FlagType {
    ALFA,
    BRAVO,
    DELTA,
    ECO,
    FOXTROT,
}

data class MaritimeCourse(
    val id: String,
    val flagType: FlagType,
    val flagLetter: String,
    val name: String,
    val altName: String,
    val flagDescription: String,
    val intro: String,
    val signalQuote: String,
    val extraMeaning: String,
    val historyNote: String,
    val trainingNote: String,
    val comingSoon: Boolean = false,
)

data class TimelineEvent(
    val dateLabel: String,
    val title: String,
    val description: String,
)

data class HistoryEra(
    val id: String,
    val title: String,
    val events: List<TimelineEvent>,
)

data class InfoCardItem(
    val title: String,
    val description: String,
)

enum class AboutPillarId {
    MISSION,
    VISION,
    VALUES,
}

data class AboutPillar(
    val id: AboutPillarId,
    val title: String,
    val summary: String,
    val cards: List<InfoCardItem>,
)

enum class NewsChannel {
    APP_EXCLUSIVE,
    EVENT,
    INSTAGRAM,
    FACEBOOK,
    TIKTOK,
}

enum class NewsTabFilter {
    ALL,
    APP_ONLY,
    EVENTS,
    INSTAGRAM,
    OTHER_SOCIALS,
}

data class NewsPost(
    val id: String,
    val channel: NewsChannel,
    val badgeLabel: String,
    val title: String,
    val summary: String,
    val fullBody: String,
    val dateLabel: String,
    val locationOrHandle: String,
    val externalUrl: String? = null,
    val flagType: FlagType? = null,
    val useCoverImage: Boolean = false,
    val isPastEvent: Boolean = false,
)
