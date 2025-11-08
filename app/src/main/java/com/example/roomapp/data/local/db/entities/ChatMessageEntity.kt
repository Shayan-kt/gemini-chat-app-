package com.example.roomapp.data.local.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ChatTable")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true)
    val id : Int = 0,
    val message : String,
    val isUserMessage : Boolean
)
