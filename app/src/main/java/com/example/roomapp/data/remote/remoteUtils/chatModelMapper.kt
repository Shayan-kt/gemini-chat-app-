package com.example.roomapp.data.remote.remoteUtils

import com.example.roomapp.data.local.db.entities.ChatMessageEntity
import com.example.roomapp.data.remote.model.ChatModel

fun ChatModel.toEntity(): ChatMessageEntity {
    return ChatMessageEntity(
        id = 0,
        message = this.message,
        isUserMessage = this.isUserMessage
    )
}

fun ChatMessageEntity.toUiModel(): ChatModel{
    return ChatModel(
        isUserMessage = this.isUserMessage,
        message = this.message
    )
}