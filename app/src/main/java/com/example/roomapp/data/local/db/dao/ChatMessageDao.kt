package com.example.roomapp.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.roomapp.data.local.db.entities.ChatMessageEntity

@Dao
interface ChatMessageDao {
    @Insert
    suspend fun addMessage(chatMessage : ChatMessageEntity)

    @Query("select * from ChatTable")
    suspend fun getAllMessages():List<ChatMessageEntity>
}