package com.example.prepsutra.domain.repository

import com.example.prepsutra.domain.model.Resource
import com.example.prepsutra.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun getCurrentUser(): Flow<User?>
    suspend fun login(email: String, password: String): Resource<User>
    suspend fun register(name: String, email: String, password: String): Resource<User>
    suspend fun googleLogin(idToken: String): Resource<User>
    suspend fun logout(): Resource<Unit>
    suspend fun isLoggedIn(): Boolean
}
