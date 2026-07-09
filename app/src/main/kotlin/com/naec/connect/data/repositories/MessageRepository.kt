package com.naec.connect.data.repositories

import com.naec.connect.data.models.Message
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

interface MessageRepository {
    fun getMessages(): Flow<List<Message>>
    fun getUnreadMessageCount(): Flow<Int>
    suspend fun sendMessage(message: Message)
    suspend fun markAsRead(messageId: String)
}

@Singleton
class MessageRepositoryImpl @Inject constructor() : MessageRepository {
    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    private val _unreadCount = MutableStateFlow(0)

    override fun getMessages(): Flow<List<Message>> = _messages
    override fun getUnreadMessageCount(): Flow<Int> = _unreadCount

    override suspend fun sendMessage(message: Message) {
        val current = _messages.value.toMutableList()
        current.add(message)
        _messages.value = current
    }

    override suspend fun markAsRead(messageId: String) {
        val updated = _messages.value.map { 
            if (it.id == messageId) it.copy(isRead = true) else it 
        }
        _messages.value = updated
    }
}
