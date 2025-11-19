package com.dam2.practicatrifuncion

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

object MyVieModel : ViewModel() {

    private val TAG_LOG = "miDebug"

    val _estadoFlow = MutableStateFlow(Estados.Estado1)
    val _estadoTextoFlow = MutableStateFlow("")


    init {
        Log.d(
            TAG_LOG,
            "Inicializando el ViewModel - Estado: ${Estados.Estado1.name}"
        )
    }

    fun mostrarTexto() {
        var cantidad = 0
        val texto = "Botón del ESTADO1 activado ${cantidad}"
        _estadoTextoFlow.value = texto
        cantidad++
    }

    fun cuentaAtras() {
        for (i in 5 downTo 0) {
            Log.d(TAG_LOG, "Cuenta atrás: $i")
        }
    }

    fun sonidoLog() {
        Log.d(TAG_LOG, "Log desde el ESTADO3")
    }

    fun siguienteEstado() {
        _estadoFlow.value = when (_estadoFlow.value) {
            Estados.Estado1 -> Estados.Estado2
            Estados.Estado2 -> Estados.Estado3
            Estados.Estado3 -> Estados.Estado1
        }
    }




}