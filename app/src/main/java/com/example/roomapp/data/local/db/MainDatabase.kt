package com.example.roomapp.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.roomapp.data.local.db.dao.ChatMessageDao
import com.example.roomapp.data.local.db.entities.ChatMessageEntity

@Database(
    entities = [ChatMessageEntity::class],
    version = 1
)
abstract class MainDatabase : RoomDatabase(){
    abstract fun messageDao (): ChatMessageDao
}