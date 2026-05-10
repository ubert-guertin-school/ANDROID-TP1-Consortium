package ca.qc.cstj.consortium.core

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toJavaLocalDateTime
import kotlinx.datetime.toLocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.time.Clock


fun LocalDateTime.Companion.now(): LocalDateTime {
    return Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
}

fun LocalDateTime.format(format: String = Constants.DATETIME_PATTERN): String {
    val formatter = DateTimeFormatter.ofPattern(format, Locale.getDefault())
    return this.toJavaLocalDateTime().format(formatter)
}

