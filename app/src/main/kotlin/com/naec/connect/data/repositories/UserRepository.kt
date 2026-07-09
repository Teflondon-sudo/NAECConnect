package com.naec.connect.data.repositories

import com.naec.connect.data.models.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

interface UserRepository {
    fun getCurrentUser(): Flow<User?>
    suspend fun updateUser(user: User)
    suspend fun logout()
}

@Singleton
class UserRepositoryImpl @Inject constructor() : UserRepository {
    private val _currentUser = MutableStateFlow<User?>(null)

    override fun getCurrentUser(): Flow<User?> = _currentUser

    override suspend fun updateUser(user: User) {
        _currentUser.value = user
    }

    override suspend fun logout() {
        _currentUser.value = null
    }
}
