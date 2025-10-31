package com.example.canastaapp.auth.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class AuthEntity(
    @PrimaryKey
    val id:Int,
    val username : String,
    val password : String
)
