package com.example.prepsutra.data.repository

import com.example.prepsutra.data.local.dao.UserDao
import com.example.prepsutra.data.mappers.toDomain
import com.example.prepsutra.data.mappers.toEntity
import com.example.prepsutra.data.remote.api.PrepSutraApiService
import com.example.prepsutra.data.remote.dto.GoogleLoginRequest
import com.example.prepsutra.data.remote.dto.LoginRequest
import com.example.prepsutra.data.remote.dto.RegisterRequest
import com.example.prepsutra.domain.model.Resource
import com.example.prepsutra.domain.model.User
import com.example.prepsutra.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val apiService: PrepSutraApiService,
    private val userDao: UserDao
) : AuthRepository {

    override fun getCurrentUser(): Flow<User?> {
        return userDao.getCurrentUser().map { it?.toDomain() }
    }

    override suspend fun login(email: String, password: String): Resource<User> {
        return try {
            val response = apiService.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body()?.success == true) {
                val authResponse = response.body()!!
                val user = authResponse.user!!
                val userEntity = user.toEntity(authResponse.token)
                
                // Clear previous users and save new user
                userDao.logoutAllUsers()
                userDao.insertUser(userEntity)
                
                Resource.Success(userEntity.toDomain())
            } else {
                Resource.Error(response.body()?.message ?: "Login failed")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Network error")
        }
    }

    override suspend fun register(name: String, email: String, password: String): Resource<User> {
        return try {
            val response = apiService.register(RegisterRequest(name, email, password))
            if (response.isSuccessful && response.body()?.success == true) {
                val authResponse = response.body()!!
                val user = authResponse.user!!
                val userEntity = user.toEntity(authResponse.token)
                
                userDao.logoutAllUsers()
                userDao.insertUser(userEntity)
                
                Resource.Success(userEntity.toDomain())
            } else {
                Resource.Error(response.body()?.message ?: "Registration failed")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Network error")
        }
    }

    override suspend fun googleLogin(idToken: String): Resource<User> {
        return try {
            val response = apiService.googleLogin(GoogleLoginRequest(idToken))
            if (response.isSuccessful && response.body()?.success == true) {
                val authResponse = response.body()!!
                val user = authResponse.user!!
                val userEntity = user.toEntity(authResponse.token)
                
                userDao.logoutAllUsers()
                userDao.insertUser(userEntity)
                
                Resource.Success(userEntity.toDomain())
            } else {
                Resource.Error(response.body()?.message ?: "Google login failed")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Network error")
        }
    }

    override suspend fun logout(): Resource<Unit> {
        return try {
            apiService.logout()
            userDao.logoutAllUsers()
            Resource.Success(Unit)
        } catch (e: Exception) {
            // Even if API call fails, logout locally
            userDao.logoutAllUsers()
            Resource.Success(Unit)
        }
    }

    override suspend fun isLoggedIn(): Boolean {
        return userDao.getCurrentUser().map { it?.isLoggedIn == true }.let { flow ->
            var result = false
            flow.collect { result = it }
            result
        }
    }
}
