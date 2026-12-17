package com.zirakusa.ahorrofamiliar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.zirakusa.ahorrofamiliar.data.repository.AuthRepository
import com.zirakusa.ahorrofamiliar.ui.screens.LoginScreen
import com.zirakusa.ahorrofamiliar.ui.theme.AhorroFamiliarTheme
import com.zirakusa.ahorrofamiliar.ui.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {

    private lateinit var authViewModel: AuthViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // TODO: Initialize Supabase client here
        // val supabase = createSupabaseClient(...)
        // val authRepository = AuthRepository(supabase.auth)
        // authViewModel = ViewModelProvider(this, AuthViewModelFactory(authRepository)).get(AuthViewModel::class.java)

        setContent {
            AhorroFamiliarTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // TODO: Navigate based on login state
                    LoginScreen(
                        onLoginClick = { email, password ->
                            // authViewModel.setEmail(email)
                            // authViewModel.setPassword(password)
                            // authViewModel.login()
                        },
                        onSignupClick = { email, password ->
                            // authViewModel.setEmail(email)
                            // authViewModel.setPassword(password)
                            // authViewModel.signup()
                        }
                    )
                }
            }
        }
    }
}
