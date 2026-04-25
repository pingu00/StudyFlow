package com.phil.studyflow.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.phil.studyflow.model.TaskPriority
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskScreen(
    onSaveClick: (String, String, String, TaskPriority) -> Unit,
    onBackClick: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var courseName by remember { mutableStateOf("") }
    var dueDate by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf(TaskPriority.MEDIUM) }
    var expanded by remember { mutableStateOf(false) }

    var titleError by remember { mutableStateOf(false) }
    var courseError by remember { mutableStateOf(false) }
    var dueDateError by remember { mutableStateOf(false) }

    val isFormValid =
        title.isNotBlank() &&
                courseName.isNotBlank() &&
                dueDate.isNotBlank() &&
                isValidDueDate(dueDate.trim())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Task") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    titleError = false
                },
                label = { Text("Title") },
                isError = titleError,
                supportingText = {
                    if (titleError) Text("Title is required")
                },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = courseName,
                onValueChange = {
                    courseName = it
                    courseError = false
                },
                label = { Text("Course Name") },
                isError = courseError,
                supportingText = {
                    if (courseError) Text("Course name is required")
                },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = dueDate,
                onValueChange = {
                    dueDate = it
                    dueDateError = false
                },
                label = { Text("Due Date") },
                placeholder = { Text("e.g. Apr 25") },
                isError = dueDateError,
                supportingText = {
                    if (dueDateError) Text("Enter date like Apr 25")
                },
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = priority.name,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Priority") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    TaskPriority.entries.forEach { item ->
                        DropdownMenuItem(
                            text = { Text(item.name) },
                            onClick = {
                                priority = item
                                expanded = false
                            }
                        )
                    }
                }
            }

            Button(
                onClick = {
                    titleError = title.isBlank()
                    courseError = courseName.isBlank()
                    dueDateError = dueDate.isBlank() || !isValidDueDate(dueDate.trim())

                    if (!titleError && !courseError && !dueDateError) {
                        onSaveClick(
                            title.trim(),
                            courseName.trim(),
                            dueDate.trim(),
                            priority
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Task")
            }
        }
    }
}

private fun isValidDueDate(input: String): Boolean {
    val regex = Regex("^[A-Z][a-z]{2} \\d{1,2}$")
    return regex.matches(input)
}