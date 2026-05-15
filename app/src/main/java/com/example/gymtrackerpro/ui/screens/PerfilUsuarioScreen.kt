package com.example.gymtrackerpro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gymtrackerpro.data.RutinaDao
import com.example.gymtrackerpro.data.UsuarioDao

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerfilUsuarioScreen(
    navController: NavController,
    usuarioDao: UsuarioDao,
    rutinaDao: RutinaDao,
    usuarioId: Int
) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var totalRutinas by remember { mutableStateOf(0) }
    var volumen by remember { mutableStateOf(0.0) }

    LaunchedEffect(Unit) {
        usuarioDao.buscarPorId(usuarioId)?.let {
            nombre = it.nombre
            email = it.email
            fecha = it.fechaRegistro
        }
        totalRutinas = rutinaDao.contarRutinas(usuarioId)
        volumen = rutinaDao.calcularVolumenTotal(usuarioId) ?: 0.0
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Perfil") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Información personal", style = MaterialTheme.typography.titleMedium)
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Nombre: $nombre")
                    Text("Email: $email")
                    Text("Miembro desde: $fecha")
                }
            }

            Spacer(Modifier.height(8.dp))
            Text("Estadísticas", style = MaterialTheme.typography.titleMedium)
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Total de rutinas registradas: $totalRutinas")
                    Text("Volumen total levantado: ${"%.1f".format(volumen)} kg")
                }
            }

            Spacer(Modifier.weight(1f))
            Button(
                onClick = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                ),
                modifier = Modifier.fillMaxWidth()
            ) { Text("Cerrar Sesión") }
        }
    }
}