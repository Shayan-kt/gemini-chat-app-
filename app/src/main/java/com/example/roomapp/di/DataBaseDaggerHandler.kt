package com.example.roomapp.di

import android.app.Application
import androidx.room.Room
import com.example.roomapp.data.local.ChatRepository
import com.example.roomapp.data.local.db.MainDatabase
import com.example.roomapp.data.local.db.dao.ChatMessageDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DataBaseDaggerHandler {
    @Provides
    @Singleton
    fun provideDatabase(context: Application): MainDatabase =
        Room.databaseBuilder(
            context,
            MainDatabase::class.java,
            name = "ChatDataBase"
        ).build()

    @Provides
    fun provideDao(db : MainDatabase) : ChatMessageDao = db.messageDao()
}