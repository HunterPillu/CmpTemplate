package com.cmp.template.data.repository

import com.cmp.template.data.local.UserDao
import com.cmp.template.data.local.UserEntity
import com.cmp.template.data.model.User
import com.cmp.template.data.remote.ApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepository(
    private val apiService: ApiService,
    private val userDao: UserDao
) {
    fun getUsersLocal(): Flow<List<User>> {
        return userDao.getAllUsers().map { entities ->
            entities.map { User(it.id, it.name, it.email) }
        }
    }

    suspend fun refreshUsers() {
        val remoteUsers = apiService.getUsers()
        remoteUsers.forEach { user ->
            userDao.insertUser(UserEntity(user.id, user.name, user.email))
        }
    }
}
