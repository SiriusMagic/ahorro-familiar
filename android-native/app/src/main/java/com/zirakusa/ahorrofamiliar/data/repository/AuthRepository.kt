package com.zirakusa.ahorrofamiliar.data.repository

data class LocalUser(val email: String = "", val id: String = "")

class AuthRepository {

    suspend fun login(email: String, password: String): LocalUser? {
        return if (email.isNotEmpty() && password.isNotEmpty()) {
            LocalUser(email = email, id = email.hashCode().toString())
        } else {
            throw Exception("Login failed: invalid credentials")
        }
    }

    suspend fun signup(email: String, password: String): LocalUser? {
        return if (email.isNotEmpty() && password.isNotEmpty()) {
            LocalUser(email = email, id = email.hashCode().toString())
        } else {
            throw Exception("Signup failed: invalid credentials")
        }
    }

    suspend fun logout() {
        // Local logout
    }

    suspend fun getCurrentUser(): LocalUser? {
        return null
    }

    suspend fun refreshSession(): LocalUser? {
        return null
    }
}
