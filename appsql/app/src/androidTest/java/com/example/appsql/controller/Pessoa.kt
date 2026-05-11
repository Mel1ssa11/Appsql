package com.example.appsql.controller

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pessoa")

data class Pessoa(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val nome: String,
    val idade: Int
)
