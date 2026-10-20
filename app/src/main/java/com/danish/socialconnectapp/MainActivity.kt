package com.danish.socialconnectapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.danish.designsystem.theme.SocialConnectTheme
import com.danish.socialconnectapp.ui.theme.SocialConnectAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SocialConnectTheme {
            }
        }
    }
}