package desenvolvimento_mobile.to_do.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import desenvolvimento_mobile.to_do.viewmodel.TaskViewModel
import desenvolvimento_mobile.to_do.data.task.Task

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: TaskViewModel, navController: NavController) {
    val tasks by viewModel.tasks.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var expandedFabMenu by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { viewModel.loadTasks() }

    val tarefasNaoConcluidas = tasks.filter { !it.concluida }
    val tarefasConcluidas = tasks.filter { it.concluida }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 30.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Minhas Tarefas",
                            color = Color.White,
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF006E6D)
                )
            )
        },

        floatingActionButton = {
            Box {
                FloatingActionButton(
                    onClick = { expandedFabMenu = !expandedFabMenu },
                    containerColor = Color(0xFF006E6D)
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Adicionar",
                        tint = Color.White)
                }
                DropdownMenu(
                    expanded = expandedFabMenu,
                    onDismissRequest = { expandedFabMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Nova Tarefa") },
                        onClick = {
                            expandedFabMenu = false
                            navController.navigate("taskForm/novo")
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Nova Categoria") },
                        onClick = {
                            expandedFabMenu = false
                            navController.navigate("categoriaForm")
                        }
                    )
                }
            }
        },

        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        label = { Text("Pesquisar tarefas...") },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF006E6D),
                            focusedLabelColor = Color(0xFF006E6D),
                            cursorColor = Color(0xFF006E6D)
                        )
                    )
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (searchQuery.isBlank()) {
                                viewModel.loadTasks()
                            } else {
                                viewModel.searchTasks(searchQuery)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF006E6D)),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .height(56.dp)
                            .offset(y = 4.5.dp)
                    ) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Pesquisar",
                            tint = Color.White,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                    }
                }

                if (tasks.isEmpty()) {
                    Text(
                        "Nenhuma tarefa encontrada",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        color = Color.Gray
                    )
                } else {
                    LazyColumn {
                        if (tarefasNaoConcluidas.isNotEmpty()) {
                            item {
                                Text(
                                    "Tarefas Pendentes",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color(0xFF006E6D),
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }
                            items(tarefasNaoConcluidas) { task ->
                                TaskItem(
                                    task = task,
                                    onCheckedChange = { viewModel.toggleCompleted(task) },
                                    onDelete = { viewModel.deleteTask(task) },
                                    onEdit = { navController.navigate("taskForm/${task.id}") }
                                )
                            }
                        }

                        if (tarefasConcluidas.isNotEmpty()) {
                            item {
                                Text(
                                    "Tarefas Concluídas",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color(0xFF006E6D),
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }
                            items(tarefasConcluidas) { task ->
                                TaskItem(
                                    task = task,
                                    onCheckedChange = { viewModel.toggleCompleted(task) },
                                    onDelete = { viewModel.deleteTask(task) },
                                    onEdit = { navController.navigate("taskForm/${task.id}") }
                                )
                            }
                        }
                    }
                }
            }
        }
    )
}

@Composable
fun TaskItem(task: Task, onCheckedChange: () -> Unit, onDelete: () -> Unit, onEdit: () -> Unit) {
    Card(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.concluida,
                onCheckedChange = { onCheckedChange() },
                colors = CheckboxDefaults.colors(checkedColor = Color(0xFF006E6D))
            )

            Spacer(Modifier.width(8.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    task.titulo,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (task.concluida) TextDecoration.LineThrough else null,
                    color = if (task.concluida) Color.Gray else Color.Unspecified
                )
                Text(
                    task.descricao,
                    style = MaterialTheme.typography.bodySmall,
                    textDecoration = if (task.concluida) TextDecoration.LineThrough else null,
                    color = if (task.concluida) Color.Gray else Color.Unspecified
                )

                Spacer(Modifier.height(6.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PriorityChip(task.prioridade.name)
                    CategoryChip(task.categoria)
                }
            }

            Row {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar", tint = Color(0xFF006E6D))
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Default.Delete, contentDescription = "Excluir", tint = Color(0xFFB00020))
                }
            }
        }
    }
}

@Composable
fun PriorityChip(priority: String) {
    val color = when (priority.lowercase()) {
        "baixa" -> Color(0xFFFFF59D)
        "média", "media" -> Color(0xFFFFCC80)
        "alta" -> Color(0xFFFF8A80)
        else -> Color.LightGray
    }

    Box(
        modifier = Modifier
            .background(color, shape = RoundedCornerShape(12.dp))
            .padding(horizontal = 10.dp, vertical = 2.dp)
    ) {
        Text(text = priority, color = Color.Black, fontSize = 12.sp)
    }
}

@Composable
fun CategoryChip(category: String) {
    Box(
        modifier = Modifier
            .background(Color(0xFF90CAF9), shape = RoundedCornerShape(12.dp))
            .padding(horizontal = 10.dp, vertical = 2.dp)
    ) {
        Text(text = category.uppercase(), color = Color.Black, fontSize = 12.sp)
    }
}