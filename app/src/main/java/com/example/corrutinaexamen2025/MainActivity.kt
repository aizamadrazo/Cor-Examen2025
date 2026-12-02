package com.example.corrutinaexamen2025

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.yield

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiPantalla()
        }

    }
        private var texto by mutableStateOf("")
        private var botonenable by mutableStateOf(true)

        @Composable
        fun MiPantalla() {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .border(1.dp, Color.Gray)
                    .padding(8.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Texto
                Text(
                    text = texto,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Se ban a pmosyta datos
                Text(text = "log:")


                Spacer(modifier = Modifier.height(16.dp))

            }
                    // Hasi
                    Button(
                        onClick = {
                            lifecycleScope.launch {
                                hasi()
                            }
                        },
                        enabled = botonenable,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Hasi")
                    }

                    // Utiz
                    Button(
                        onClick = { utzi() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Utzi")
                    }


            }
        }

//un launch debulebe job
        var job: Job? = null

        suspend fun hasi() {

            job = lifecycleScope.launch(Dispatchers.Default) {
                try {
                    yield()
                    texto += "Empieza a crear galllertasss"

                        launch() {
                            val nombre = "maquina1"
                            galletas(nombre)
                        }

                        launch() {
                            val nombre = "maquina2"
                            galletas(nombre)
                        }


                } catch (e: CancellationException) {
                    withContext(Dispatchers.Main) {

                        texto += "\n COruntina cnacelada "
                    }
                } finally {
                    //para volver al hilo principal con Dispatcher.Main (usamso main porqeu es el que devuleve al hilo rincipal )
                    withContext(Dispatchers.Main) {
                        botonenable = true
                    }
                }
            }

            job?.join()
            texto += "acabdo"


        }




    fun utzi() {
            job?.cancel()
        }


    suspend fun galletas(nombre : String){
        var i = 0
        try {
            repeat(100000){
                yield()
                if(i%100 == 0){
                    texto += "$nombre 100 galletas"
                }
            }

        }catch (e: CancellationException){
            texto += "error"
        }
    }

    }
