package com.example.navigation

object MaritimeRoutes {
    const val HOME = "inicio"
    const val NEWS = "noticias"
    const val ABOUT = "nosotros"
    const val ABOUT_DETAIL = "nosotros/{pillarId}"
    const val ORG_CHART = "organigrama"
    const val ORG_GROUPING = "agrupacion"
    const val ORG_PROFILE = "perfil/{memberId}"
    const val HISTORY = "historia"
    const val COURSES = "cursos"
    const val COURSE_DETAIL = "curso/{courseId}"
    const val MEMBERS = "miembros"
    const val ADMISSION = "admision"

    fun aboutDetail(pillarId: String) = "nosotros/$pillarId"
    fun orgProfile(memberId: String) = "perfil/$memberId"
    fun courseDetail(courseId: String) = "curso/$courseId"
}
