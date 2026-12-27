package com.vananh.studyplanner.model

import java.util.UUID

enum class TaskPriority(val label: String, val sortOrder: Int) {
    HIGH("Cao", 0),
    MEDIUM("Trung bình", 1),
    LOW("Thấp", 2);

    companion object {
        fun fromName(value: String?): TaskPriority {
            return entries.firstOrNull { it.name == value } ?: MEDIUM
        }
    }
}

enum class TaskFilter(val label: String) {
    ALL("Tất cả"),
    PENDING("Chưa xong"),
    COMPLETED("Đã xong")
}

data class StudyTask(
    val id: String = UUID.randomUUID().toString(),
    val subject: String,
    val title: String,
    val deadline: String,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val isCompleted: Boolean = false
)
