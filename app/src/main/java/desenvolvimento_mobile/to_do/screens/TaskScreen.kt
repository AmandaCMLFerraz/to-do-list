package desenvolvimento_mobile.to_do.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import desenvolvimento_mobile.to_do.data.categoria.Categoria
import desenvolvimento_mobile.to_do.data.prioridade.Prioridade
import desenvolvimento_mobile.to_do.data.task.Task
import desenvolvimento_mobile.to_do.viewmodel.CategoriaViewModel
import desenvolvimento_mobile.to_do.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(
    taskViewModel: TaskViewModel,
    categoriaViewModel: CategoriaViewModel,
    navController: NavHostController,
    taskId: String? = null
) {
    val corTema = Color(0xFF006E6D)

    var titulo by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var prioridadeSelecionada by remember { mutableStateOf(Prioridade.MEDIA) }
    var categoriaSelecionada by remember { mutableStateOf<Categoria?>(null) }

    val categorias by categoriaViewModel.categorias.collectAsState(initial = emptyList())
    var expandedCategoria by remember { mutableStateOf(false) }
    var expandedPrioridade by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { categoriaViewModel.loadCategorias() }

    LaunchedEffect(taskId, categorias) {
        if (taskId != null && taskId != "novo") {
            taskViewModel.loadTasks()
            val tarefa = taskViewModel.tasks.value.find { it.id.toString() == taskId }
            tarefa?.let {
                titulo = it.titulo
                descricao = it.descricao
                prioridadeSelecionada = it.prioridade
                categoriaSelecionada = categorias.find { c -> c.nome == it.categoria }
            }
        }
    }

    val isEditMode = taskId != null && taskId != "novo"

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = corTema),
                title = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 30.dp)
                    ) {
                        IconButton(
                            onClick = { navController.navigate("main") },
                            modifier = Modifier.align(Alignment.CenterStart)
                        ) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Voltar",
                                tint = Color.White
                            )
                        }

                        Text(
                            text = "Nova Tarefa",
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
            )
        },

        content = { padding ->
            Column(
                modifier = Modifier.padding(padding).padding(12.dp)
            ) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = corTema,
                        cursorColor = corTema,
                        focusedLabelColor = corTema,
                        unfocusedBorderColor = Color.Gray
                    )
                )

                Spacer(Modifier.height(8.dp))

                OutlinedTextField(
                    value = descricao,
                    onValueChange = { descricao = it },
                    label = { Text("Descrição") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = corTema,
                        cursorColor = corTema,
                        focusedLabelColor = corTema,
                        unfocusedBorderColor = Color.Gray
                    )
                )

                Spacer(Modifier.height(8.dp))

                Box {
                    OutlinedTextField(
                        value = prioridadeSelecionada.name,
                        onValueChange = {},
                        label = { Text("Prioridade") },
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = {
                            IconButton(onClick = { expandedPrioridade = !expandedPrioridade }) {
                                Icon(Icons.Default.ArrowDropDown, contentDescription = "Abrir Dropdown")
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = corTema,
                            focusedLabelColor = corTema,
                            unfocusedBorderColor = Color.Gray
                        )
                    )

                    DropdownMenu(
                        expanded = expandedPrioridade,
                        onDismissRequest = { expandedPrioridade = false }
                    ) {
                        Prioridade.values().forEach { prioridade ->
                            DropdownMenuItem(
                                text = { Text(prioridade.name) },
                                onClick = {
                                    prioridadeSelecionada = prioridade
                                    expandedPrioridade = false
                                }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))

                Box {
                    OutlinedTextField(
                        value = categoriaSelecionada?.nome ?: "",
                        onValueChange = {},
                        label = { Text("Categoria") },
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = {
                            IconButton(onClick = { expandedCategoria = !expandedCategoria }) {
                                Icon(Icons.Default.ArrowDropDown, contentDescription = "Abrir Dropdown")
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = corTema,
                            focusedLabelColor = corTema,
                            unfocusedBorderColor = Color.Gray
                        )
                    )

                    DropdownMenu(
                        expanded = expandedCategoria,
                        onDismissRequest = { expandedCategoria = false }
                    ) {
                        categorias.forEach { cat ->
                            DropdownMenuItem(
                                text = { Text(cat.nome) },
                                onClick = {
                                    categoriaSelecionada = cat
                                    expandedCategoria = false
                                }
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (titulo.isNotBlank() && categoriaSelecionada != null) {
                            if (isEditMode) {
                                taskViewModel.updateTask(
                                    Task(
                                        id = taskId!!.toInt(),
                                        titulo = titulo,
                                        descricao = descricao,
                                        categoria = categoriaSelecionada!!.nome,
                                        prioridade = prioridadeSelecionada
                                    )
                                )
                            } else {
                                taskViewModel.addTask(
                                    Task(
                                        titulo = titulo,
                                        descricao = descricao,
                                        categoria = categoriaSelecionada!!.nome,
                                        prioridade = prioridadeSelecionada
                                    )
                                )
                            }
                            navController.popBackStack()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = corTema),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(if (isEditMode) "Atualizar" else "Salvar")
                }
            }
        }
    )
}
