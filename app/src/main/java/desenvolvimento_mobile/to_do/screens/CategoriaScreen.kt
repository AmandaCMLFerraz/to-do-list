package desenvolvimento_mobile.to_do.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavHostController
import desenvolvimento_mobile.to_do.data.categoria.Categoria
import desenvolvimento_mobile.to_do.viewmodel.CategoriaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriaScreen(viewModel: CategoriaViewModel, navController: NavHostController) {
    val corTema = Color(0xFF006E6D)
    val categorias by viewModel.categorias.collectAsState()
    var nome by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { viewModel.loadCategorias() }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = corTema),
                title = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 10.dp)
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
                            text = "Cadastro de Categorias",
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
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
            ) {
                OutlinedTextField(
                    value = nome,
                    onValueChange = { nome = it.uppercase() },
                    label = { Text("Nova categoria") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = corTema,
                        focusedLabelColor = corTema,
                        cursorColor = corTema,
                        unfocusedBorderColor = Color.Gray
                    )
                )

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (nome.isNotBlank()) {
                            viewModel.addCategoria(nome)
                            nome = ""
                        }
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = corTema)
                ) {
                    Text("Adicionar Categoria")
                }

                Spacer(Modifier.height(16.dp))

                LazyColumn {
                    items(categorias) { cat: Categoria ->
                        Card(
                            Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = cat.nome.uppercase(),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.Black
                                )
                                IconButton(onClick = { viewModel.deleteCategoria(cat) }) {
                                    Icon(
                                        Icons.Default.Delete,
                                        contentDescription = "Excluir",
                                        tint = corTema
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    )
}
