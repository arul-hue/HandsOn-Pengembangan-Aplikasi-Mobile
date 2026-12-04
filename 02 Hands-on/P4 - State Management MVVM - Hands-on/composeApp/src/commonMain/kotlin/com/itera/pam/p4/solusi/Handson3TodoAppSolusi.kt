package com.itera.pam.p4.solusi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Latihan 3: Todo App dengan ViewModel — implementasi MVVM pattern (slide P4 hal. 31)
//
// Checklist:
// [ ] Data class Todo
// [ ] TodoUiState dengan list
// [ ] TodoViewModel dengan StateFlow
// [ ] Add todo function
// [ ] Toggle done function
// [ ] TextField untuk input
// [ ] LazyColumn untuk list
// [ ] Checkbox untuk done

data class TodoSolusi(val id: Int, val text: String, val done: Boolean)

data class TodoUiStateSolusi(
    val todos: List<TodoSolusi> = emptyList(),
    val input: String = ""
)

class TodoViewModelSolusi : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiStateSolusi())
    val uiState: StateFlow<TodoUiStateSolusi> = _uiState.asStateFlow()

    fun onInputChange(text: String) {
        _uiState.update { it.copy(input = text) }
    }

    fun addTodo() {
        if (_uiState.value.input.isBlank()) return
        _uiState.update {
            it.copy(
                todos = it.todos + TodoSolusi(it.todos.size, it.input, false),
                input = ""
            )
        }
    }

    fun toggleTodo(id: Int) {
        _uiState.update { s ->
            s.copy(
                todos = s.todos.map { todo ->
                    if (todo.id == id) todo.copy(done = !todo.done) else todo
                }
            )
        }
    }
}

@Composable
fun Handson3ScreenSolusi(viewModel: TodoViewModelSolusi = viewModel { TodoViewModelSolusi() }) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: Todo App dengan ViewModel")

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = uiState.input,
                onValueChange = viewModel::onInputChange,
                modifier = Modifier.weight(1f),
                label = { Text("Todo baru") }
            )
            Button(onClick = viewModel::addTodo) {
                Text("Tambah")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(uiState.todos, key = { it.id }) { todo ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = todo.done,
                        onCheckedChange = { viewModel.toggleTodo(todo.id) }
                    )
                    Text(
                        text = todo.text,
                        textDecoration = if (todo.done) TextDecoration.LineThrough else null
                    )
                }
            }
        }
    }
}

// Penjelasan:
// - Model: TodoSolusi (satu todo) dan TodoUiStateSolusi (daftar todo + input).
// - ViewModel: TodoViewModelSolusi menyimpan _uiState (MutableStateFlow) dan mengekspos uiState read-only.
// - update { it.copy(...) } membuat state baru tanpa mengubah state lama (immutable).
// - View memakai collectAsState() agar UI ikut berubah saat state di ViewModel berubah.
// - id dipakai sebagai key di LazyColumn supaya item tidak tertukar saat daftar berubah.
