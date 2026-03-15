package com.example.sincethen.data

import kotlinx.coroutines.flow.Flow

class EventRepository(private val dao: EventDao) {
    fun observeAll(): Flow<List<EventEntity>> = dao.observeAll()
    suspend fun getAll(): List<EventEntity> = dao.getAll()
    suspend fun getById(id: Long): EventEntity? = dao.getById(id)
    suspend fun insert(event: EventEntity): Long = dao.insert(event)
    suspend fun update(event: EventEntity) = dao.update(event)
    suspend fun delete(event: EventEntity) = dao.delete(event)
}
