package com.dam2.practicatrifuncion

class Datos {
}

enum class Estados(val nombre: String, val function: (MyVieModel) -> Unit) {
    Estado1("Estado texto 1", { vm -> vm.mostrarTexto() }),
    Estado2("Estado cuenta atrás", { vm -> vm.cuentaAtras() }),
    Estado3("Estado log", { vm -> vm.sonidoLog() });
}
