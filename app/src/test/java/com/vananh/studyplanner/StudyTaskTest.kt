package com.vananh.studyplanner

import com.vananh.studyplanner.model.StudyTask
import com.vananh.studyplanner.model.TaskPriority
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class StudyTaskTest {
    @Test
    fun priorityFromName_fallsBackToMedium() {
        assertEquals(TaskPriority.HIGH, TaskPriority.fromName("HIGH"))
        assertEquals(TaskPriority.MEDIUM, TaskPriority.fromName("UNKNOWN"))
        assertEquals(TaskPriority.MEDIUM, TaskPriority.fromName(null))
    }

    @Test
    fun studyTask_defaultsAreValid() {
        val task = StudyTask(
            subject = "Android",
            title = "Nộp bài tập 2",
            deadline = "31/12/2026"
        )
        assertEquals(TaskPriority.MEDIUM, task.priority)
        assertFalse(task.isCompleted)
    }
}
