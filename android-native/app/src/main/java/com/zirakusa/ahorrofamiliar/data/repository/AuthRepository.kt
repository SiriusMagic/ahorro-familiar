package com.zirakusa.ahorrofamiliar.data.repository

import io.github.supabase_community.auth.Auth
import io.github.supabase_community.auth.types.AuthUser

class AuthRepository(private val auth: Auth) {

    suspend fun login(email: String, password: String): AuthUser? {
        return try {
            auth.signInWithPassword(
                email = email,
                password = password
            )
        } catch (e: Exception) {
            throw Exception("Login failed: ${e.message}")
        }
    }

    suspend fun signup(email: String, password: String): AuthUser? {
        return try {
            auth.signUpWith(
                email = email,
                password = password
            )
        } catch (e: Exception) {
            throw Exception("Signup failed: ${e.message}")
        }
    }

    suspend fun logout() {
        try {
            auth.signOut()
        } catch (e: Exception) {
            throw Exception("Logout failed: ${e.message}")
        }
    }

    suspend fun getCurrentUser(): AuthUser? {
        return try {
            auth.currentUser
        } catch (e: Exception) {
            null
        }
    }

    suspend fun refreshSession(): AuthUser? {
        return try {
            auth.refreshCurrentSession()
        } catch (e: Exception) {
            null
        }
    }
}
