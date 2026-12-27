package com.vananh.studyplanner.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vananh.studyplanner.model.StudyTask
import com.vananh.studyplanner.model.TaskPriority

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TaskDialog(
    initialTask: StudyTask?,
    onDismiss: () -> Unit,
    onSave: (subject: String, title: String, deadline: String, priority: TaskPriority) -> Unit
) {
    var subject by remember { mutableStateOf(initialTask?.subject ?: "") }
    var title by remember { mutableStateOf(initialTask?.title ?: "") }
    var deadline by remember { mutableStateOf(initialTask?.deadline ?: "") }
    var priority by remember { mutableStateOf(initialTask?.priority ?: TaskPriority.MEDIUM) }
    var showError by remember { mutableStateOf(false) }

    val quickDeadlines = listOf("Hôm nay · 20:00", "Ngày mai · 23:59", "Cuối tuần")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (initialTask == null) "Thêm bài tập mới" else "Chỉnh sửa bài tập",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = subject,
                    onValueChange = {
                        subject = it
                        if (showError) showError = false
                    },
                    label = { Text("Môn học *") },
                    placeholder = { Text("VD: Lập trình Android") },
                    singleLine = true,
                    isError = showError && subject.isBlank(),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                        if (showError) showError = false
                    },
                    label = { Text("Nội dung bài tập *") },
                    placeholder = { Text("VD: Nộp báo cáo và link GitHub") },
                    maxLines = 3,
                    isError = showError && title.isBlank(),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = deadline,
                    onValueChange = { deadline = it },
                    label = { Text("Hạn nộp") },
                    placeholder = { Text("VD: 31/12/2026 · 23:59") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    quickDeadlines.forEach { preset ->
                        SuggestionChip(
                            onClick = { deadline = preset },
                            label = { Text(preset) }
                        )
                    }
                }

                Text(
                    text = "Mức độ ưu tiên",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TaskPriority.entries.forEach { item ->
                        FilterChip(
                            selected = priority == item,
                            onClick = { priority = item },
                            label = { Text(item.label) }
                        )
                    }
                }

                if (showError) {
                    Text(
                        text = "Vui lòng nhập đầy đủ Môn học và Nội dung bài tập.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val trimmedSubject = subject.trim()
                    val trimmedTitle = title.trim()
                    if (trimmedSubject.isEmpty() || trimmedTitle.isEmpty()) {
                        showError = true
                    } else {
                        onSave(
                            trimmedSubject,
                            trimmedTitle,
                            deadline.trim().ifEmpty { "Chưa đặt hạn" },
                            priority
                        )
                    }
                }
            ) {
                Text("Lưu")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Hủy")
            }
        }
    )
}
