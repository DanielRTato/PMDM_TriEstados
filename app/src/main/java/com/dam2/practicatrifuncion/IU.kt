package com.dam2.practicatrifuncion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun IU(vm: MyVieModel) {
    val estadoState = vm._estadoFlow.collectAsState()
    val mensajeState = vm._estadoTextoFlow.collectAsState()

    val estado = estadoState.value
    val mensaje = mensajeState.value


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    )
    {
        Text(
            text = "Estado: ${estado.nombre}\n" +
                    "Mensaje: $mensaje",

        )
        Button(
            onClick = { estado.function(vm) },

            ) {
            Text(text = "Lanza Función")
        }

        Button(
            onClick = { vm.siguienteEstado() },

            ) {
            Text(text = "Avanzar Estado")
        }
    }
}



