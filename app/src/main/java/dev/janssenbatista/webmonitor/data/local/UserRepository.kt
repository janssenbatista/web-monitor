package dev.janssenbatista.webmonitor.data.local

import kotlinx.coroutines.flow.Flow

interface UserRepository{

    abstract fun getAllUsers(): Flow<List<UserEntity>>

    abstract suspend fun save(userEntity: UserEntity)
}
