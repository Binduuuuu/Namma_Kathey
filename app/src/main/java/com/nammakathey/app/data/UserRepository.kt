package com.nammakathey.app.data

import com.nammakathey.app.model.AppLanguage
import com.nammakathey.app.model.UserAccount
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepository(private val userDao: UserDao) {
    val currentUser: Flow<UserAccount?> = userDao.observeCurrentUser().map { it?.toAccount() }

    suspend fun signUp(
        username: String,
        email: String,
        password: String,
        ageCategory: String,
        language: AppLanguage
    ): Boolean {
        if (username.isBlank() || email.isBlank() || password.isBlank()) return false
        userDao.upsert(
            UserEntity(
                email = email.trim(),
                username = username.trim(),
                password = password,
                ageCategory = ageCategory,
                preferredLanguage = language.name,
                profileImageUri = null
            )
        )
        return true
    }

    suspend fun login(login: String, password: String): Boolean {
        val user = userDao.findByLogin(login.trim()) ?: return false
        return user.password == password
    }

    suspend fun updateProfileImage(email: String, uri: String?) {
        userDao.updateProfileImage(email, uri)
    }

    private fun UserEntity.toAccount() = UserAccount(
        username = username,
        email = email,
        ageCategory = ageCategory,
        preferredLanguage = runCatching { AppLanguage.valueOf(preferredLanguage) }.getOrDefault(AppLanguage.English),
        profileImageUri = profileImageUri
    )
}
