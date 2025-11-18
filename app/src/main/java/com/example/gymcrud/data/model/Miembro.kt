package com.example.gymcrud.data.model

data class Miembro(
    var id: Long = 0,
    var nombre: String,
    var telefono: String? = null,
    var membresia: String? = null,
    var fechaRegistro: String? = null
)
