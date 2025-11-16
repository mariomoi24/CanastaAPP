package com.example.canastaapp.auth.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad de autenticación para Room que almacena credenciales básicas.
 *
 * Se utiliza para persistir el username y password localmente.
 * La clave primaria se genera automáticamente para que `insert` de Room
 * devuelva el id de fila (Long).
 *
 * @created 2025-10-27
 * @modified 2025-10-31
 */
@Entity
data class AuthEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val username: String,
    val token : String,
)
