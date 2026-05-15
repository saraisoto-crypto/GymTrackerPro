package com.example.gymtrackerpro.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuPrincipalScreen(navController: NavController, usuarioId: Int) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    "GymTracker Pro",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleLarge
                )
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text("Mis Rutinas") },
                    icon = { Icon(Icons.Default.FitnessCenter, null) },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("listaRutinas/$usuarioId")
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Agregar Rutina") },
                    icon = { Icon(Icons.Default.Add, null) },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("agregarRutina/$usuarioId")
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Mi Perfil") },
                    icon = { Icon(Icons.Default.Person, null) },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("perfil/$usuarioId")
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("GymTracker Pro") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("¡Bienvenido!", style = MaterialTheme.typography.headlineSmall)
                Text("¿Qué quieres hacer hoy?", style = MaterialTheme.typography.bodyMedium)

                Card(modifier = Modifier.fillMaxWidth().clickable {
                    navController.navigate("listaRutinas/$usuarioId")
                }) {
                    Row(modifier = Modifier.padding(20.dp)) {
                        Icon(Icons.Default.FitnessCenter, null)
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text("Mis Rutinas", style = MaterialTheme.typography.titleMedium)
                            Text("Ver y gestionar tus rutinas")
                        }
                    }
                }

                Card(modifier = Modifier.fillMaxWidth().clickable {
                    navController.navigate("agregarRutina/$usuarioId")
                }) {
                    Row(modifier = Modifier.padding(20.dp)) {
                        Icon(Icons.Default.Add, null)
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text("Nueva Rutina", style = MaterialTheme.typography.titleMedium)
                            Text("Registrar un nuevo ejercicio")
                        }
                    }
                }

                Card(modifier = Modifier.fillMaxWidth().clickable {
                    navController.navigate("perfil/$usuarioId")
                }) {
                    Row(modifier = Modifier.padding(20.dp)) {
                        Icon(Icons.Default.Person, null)
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text("Mi Perfil", style = MaterialTheme.typography.titleMedium)
                            Text("Ver estadísticas y cerrar sesión")
                        }
                    }
                }
            }
        }
    }
}