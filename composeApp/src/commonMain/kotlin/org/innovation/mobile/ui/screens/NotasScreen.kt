package org.innovation.mobile.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import kotlinx.coroutines.launch
import org.innovation.mobile.data.database.entity.Nota
import org.innovation.mobile.data.repository.NotaRepository
import org.koin.compose.koinInject

object NotasScreen : Screen {
    @Composable
    override fun Content() {
        NotasScreenContent()
    }
}

@Composable
private fun NotasScreenContent() {
    val notaRepositorio = koinInject<NotaRepository>()
    val scope = rememberCoroutineScope()
    var notas by remember { mutableStateOf<List<Nota>>(emptyList()) }
    var titulo by remember { mutableStateOf("") }
    var contenido by remember { mutableStateOf("") }

    // Cargar notas al iniciar
    LaunchedEffect(Unit) {
        cargarNotas(notaRepositorio) { notasActualizadas ->
            notas = notasActualizadas
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Formulario para agregar notas
        TextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = contenido,
            onValueChange = { contenido = it },
            label = { Text("Contenido") },
            modifier = Modifier.fillMaxWidth().height(100.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = {
                    scope.launch {
                        guardarNota(notaRepositorio, titulo, contenido)
                        titulo = ""
                        contenido = ""
                        cargarNotas(notaRepositorio) { notasActualizadas ->
                            notas = notasActualizadas
                        }
                    }
                }
            ) {
                Text("Guardar Nota")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    scope.launch {
                        eliminarNotas(notaRepositorio)
                        cargarNotas(notaRepositorio) { notasActualizadas ->
                            notas = notasActualizadas
                        }
                    }
                }
            ) {
                Text("Eliminar Todas")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Lista de notas
        LazyColumn {
            items(notas) { nota ->
                NotaItem(nota)
                Divider()
            }
        }
    }
}

@Composable
private fun NotaItem(nota: Nota) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = nota.titulo,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
        Text(text = nota.contenido)
        Text(
            text = "ID: ${nota.id}",
            fontSize = 12.sp,
            color = Color.Gray
        )
    }
}

private fun formatearFecha(timestamp: Long): String {
    // Implementación simplificada para ejemplo
    return timestamp.toString()
}

// Funciones para interactuar con la base de datos
private suspend fun guardarNota(repositorio: NotaRepository, titulo: String, contenido: String) {
    try {
        val id = repositorio.guardarNota(titulo, contenido)
        println("✅ Nota guardada correctamente con ID: $id")
    } catch (e: Exception) {
        println("❌ Error al guardar la nota: ${e.message}")
        e.printStackTrace()
    }
}

private suspend fun cargarNotas(repositorio: NotaRepository, onNotasActualizadas: (List<Nota>) -> Unit) {
    try {
        val notas = repositorio.obtenerTodasLasNotas()
        println("📋 Se cargaron ${notas.size} notas de la base de datos")
        notas.forEach { nota ->
            println("📝 Nota #${nota.id}: ${nota.titulo}")
        }
        onNotasActualizadas(notas)
    } catch (e: Exception) {
        println("❌ Error al cargar las notas: ${e.message}")
        e.printStackTrace()
        onNotasActualizadas(emptyList())
    }
}

private suspend fun eliminarNotas(repositorio: NotaRepository) {
    try {
        repositorio.eliminarTodasLasNotas()
        println("🗑️ Todas las notas han sido eliminadas")
    } catch (e: Exception) {
        println("❌ Error al eliminar las notas: ${e.message}")
        e.printStackTrace()
    }
}
