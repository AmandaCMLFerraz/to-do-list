package desenvolvimento_mobile.to_do

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.MaterialTheme
import desenvolvimento_mobile.to_do.data.ToDoDatabase
import desenvolvimento_mobile.to_do.repository.TaskRepository
import desenvolvimento_mobile.to_do.repository.CategoriaRepository
import desenvolvimento_mobile.to_do.viewmodel.TaskViewModel
import desenvolvimento_mobile.to_do.viewmodel.CategoriaViewModel
import desenvolvimento_mobile.to_do.screens.TaskScreen
import desenvolvimento_mobile.to_do.screens.MainScreen
import desenvolvimento_mobile.to_do.screens.CategoriaScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val taskDao = ToDoDatabase.getDatabase(this).taskDao()
        val taskRepository = TaskRepository(taskDao)
        val taskVmFactory = viewModelFactory { initializer { TaskViewModel(taskRepository) } }

        val categoriaDao = ToDoDatabase.getDatabase(this).categoriaDao()
        val categoriaRepository = CategoriaRepository(categoriaDao)
        val categoriaVmFactory = viewModelFactory { initializer { CategoriaViewModel(categoriaRepository) } }

        setContent {
            MaterialTheme {
                val taskViewModel: TaskViewModel = viewModel(factory = taskVmFactory)
                val categoriaViewModel: CategoriaViewModel = viewModel(factory = categoriaVmFactory)
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "main") {
                    composable("main") { MainScreen(taskViewModel, navController) }
                    composable("categoriaForm") { CategoriaScreen(categoriaViewModel, navController) }

                    composable("taskForm/{taskId}") { backStackEntry ->
                        val taskId = backStackEntry.arguments?.getString("taskId")
                        TaskScreen(taskViewModel, categoriaViewModel, navController, taskId)
                    }
                }
            }
        }
    }
}
