package dev.janssenbatista.webmonitor.data.local

import kotlinx.coroutines.flow.Flow


class RoomUserRepository(private val userDao: UserDao) : UserRepository {

    override fun getAllUsers(): Flow<List<UserEntity>> =
        userDao.getAllUsers()


    override suspend fun save(userEntity: UserEntity) {
        userDao.save(userEntity)
    }


}