package com.vananh.studyplanner.data

import android.content.Context
import com.vananh.studyplanner.model.StudyTask
import com.vananh.studyplanner.model.TaskPriority
import org.json.JSONArray
import org.json.JSONObject

class TaskStorage(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadTasks(): List<StudyTask> {
        val hasSeeded = prefs.getBoolean(KEY_SEEDED, false)
        val rawJson = prefs.getString(KEY_TASKS, null)

        if (!hasSeeded && rawJson == null) {
            val initialTasks = defaultSampleTasks()
            saveTasks(initialTasks)
            prefs.edit().putBoolean(KEY_SEEDED, true).apply()
            return initialTasks
        }

        if (rawJson.isNullOrBlank()) return emptyList()

        return try {
            val jsonArray = JSONArray(rawJson)
            buildList {
                for (i in 0 until jsonArray.length()) {
                    val obj = jsonArray.getJSONObject(i)
                    add(
                        StudyTask(
                            id = obj.optString("id"),
                            subject = obj.optString("subject"),
                            title = obj.optString("title"),
                            deadline = obj.optString("deadline"),
                            priority = TaskPriority.fromName(obj.optString("priority")),
                            isCompleted = obj.optBoolean("isCompleted", false)
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveTasks(tasks: List<StudyTask>) {
        val jsonArray = JSONArray()
        tasks.forEach { task ->
            val obj = JSONObject().apply {
                put("id", task.id)
                put("subject", task.subject)
                put("title", task.title)
                put("deadline", task.deadline)
                put("priority", task.priority.name)
                put("isCompleted", task.isCompleted)
            }
            jsonArray.put(obj)
        }
        prefs.edit()
            .putString(KEY_TASKS, jsonArray.toString())
            .putBoolean(KEY_SEEDED, true)
            .apply()
    }

    private fun defaultSampleTasks(): List<StudyTask> = listOf(
        StudyTask(
            subject = "Phát triển ứng dụng di động (TEE0419)",
            title = "Hoàn thành Bài tập số 2: Vibe coding & nộp link GitHub",
            deadline = "31/12/2026 · 23:59",
            priority = TaskPriority.HIGH,
            isCompleted = false
        ),
        StudyTask(
            subject = "Xử lý ảnh",
            title = "Ôn tập bài tập lọc không gian & biến đổi Fourier",
            deadline = "Ngày mai · 20:00",
            priority = TaskPriority.MEDIUM,
            isCompleted = false
        ),
        StudyTask(
            subject = "An toàn bảo mật thông tin",
            title = "Tổng hợp ghi chú thuật toán mã hóa đối xứng AES",
            deadline = "Đã hoàn thành",
            priority = TaskPriority.LOW,
            isCompleted = true
        )
    )

    companion object {
        private const val PREFS_NAME = "study_planner_prefs"
        private const val KEY_TASKS = "tasks_json"
        private const val KEY_SEEDED = "has_seeded_defaults"
    }
}
