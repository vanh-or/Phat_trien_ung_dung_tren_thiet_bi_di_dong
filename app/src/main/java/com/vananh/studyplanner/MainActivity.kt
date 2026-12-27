package com.vananh.studyplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.vananh.studyplanner.data.TaskStorage
import com.vananh.studyplanner.model.StudyTask
import com.vananh.studyplanner.ui.StudyPlannerScreen
import com.vananh.studyplanner.ui.theme.StudyPlannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val storage = remember { TaskStorage(applicationContext) }
            var tasks by remember { mutableStateOf(storage.loadTasks()) }

            fun updateAndSave(updated: List<StudyTask>) {
                tasks = updated
                storage.saveTasks(updated)
            }

            StudyPlannerTheme {
                StudyPlannerScreen(
                    tasks = tasks,
                    onAddTask = { subject, title, deadline, priority ->
                        val newTask = StudyTask(
                            subject = subject,
                            title = title,
                            deadline = deadline,
                            priority = priority
                        )
                        updateAndSave(listOf(newTask) + tasks)
                    },
                    onUpdateTask = { updatedTask ->
                        updateAndSave(tasks.map { if (it.id == updatedTask.id) updatedTask else it })
                    },
                    onToggleComplete = { taskId ->
                        updateAndSave(
                            tasks.map {
                                if (it.id == taskId) it.copy(isCompleted = !it.isCompleted) else it
                            }
                        )
                    },
                    onDeleteTask = { taskId ->
                        updateAndSave(tasks.filterNot { it.id == taskId })
                    }
                )
            }
        }
    }
}
