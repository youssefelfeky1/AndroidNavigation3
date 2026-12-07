package com.elfeky.androidnavigation3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.elfeky.androidnavigation3.navigation.NavigationRoot
import com.elfeky.androidnavigation3.ui.theme.AndroidNavigation3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidNavigation3Theme {
                    NavigationRoot()
            }
        }
    }
}

