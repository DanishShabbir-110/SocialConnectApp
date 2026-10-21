package com.danish.socialconnectapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.danish.datastore.core.SessionStorage
import com.danish.designsystem.theme.SocialConnectTheme
import com.danish.socialconnectapp.presentation.navigation.AppNavigation
import kotlinx.coroutines.CancellationException
import org.koin.compose.koinInject

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SocialConnectTheme {
                val sessionStorage: SessionStorage= koinInject()

                var isLoggedIn by remember {
                    mutableStateOf<Boolean?>(null)
                }

                LaunchedEffect(Unit) {
                    isLoggedIn=try{
                        !sessionStorage.getAccessToken().isNullOrBlank()
                    }catch (e: CancellationException){
                        throw e
                    }catch (e: Exception){
                        false
                    }
                }

                isLoggedIn?.let{ loggedIn->
                    AppNavigation(isLoggedIn=loggedIn)
                }
            }
        }
    }
}