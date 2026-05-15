package com.example.gymtrackerpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gymtrackerpro.data.AppDatabase
import com.example.gymtrackerpro.ui.screens.*
import com.example.gymtrackerpro.ui.theme.GymTrackerProTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = AppDatabase.getInstance(applicationContext)

        setContent {
            GymTrackerProTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "login") {
                    composable("login") {
                        LoginScreen(navController, db.usuarioDao())
                    }
                    composable("registro") {
                        RegistroScreen(navController, db.usuarioDao())
                    }
                    composable("menu/{usuarioId}") { back ->
                        val uid = back.arguments?.getString("usuarioId")!!.toInt()
                        MenuPrincipalScreen(navController, uid)
                    }
                    composable("agregarRutina/{usuarioId}") { back ->
                        val uid = back.arguments?.getString("usuarioId")!!.toInt()
                        AgregarRutinaScreen(navController, db.rutinaDao(), uid)
                    }
                    composable("listaRutinas/{usuarioId}") { back ->
                        val uid = back.arguments?.getString("usuarioId")!!.toInt()
                        ListaRutinasScreen(navController, db.rutinaDao(), uid)
                    }
                    composable("detalleRutina/{rutinaId}") { back ->
                        val rid = back.arguments?.getString("rutinaId")!!.toInt()
                        DetalleRutinaScreen(navController, db.rutinaDao(), rid)
                    }
                    composable("perfil/{usuarioId}") { back ->
                        val uid = back.arguments?.getString("usuarioId")!!.toInt()
                        PerfilUsuarioScreen(navController, db.usuarioDao(), db.rutinaDao(), uid)
                    }
                }
            }
        }
    }
}