package dev.janssenbatista.webmonitor.data.local

import java.time.LocalDateTime
import java.util.UUID

data class JobEntity(
    val id: Int,
    val title: String,
    val url: String,
    val lastExecution: LocalDateTime,
    val jobId: UUID,
    val enabledJob: Boolean
)
