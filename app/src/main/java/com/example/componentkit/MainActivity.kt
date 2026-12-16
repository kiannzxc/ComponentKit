package com.example.componentkit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.componentkit.ui.showcase.ComponentShowcaseScreen
import com.example.componentkit.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val systemDark = isSystemInDarkTheme()
            var darkTheme by rememberSaveable { mutableStateOf(systemDark) }
            var useDynamic by rememberSaveable { mutableStateOf(true) }

            AppTheme(
                darkTheme = darkTheme,
                dynamicColor = useDynamic
            ) {
                ComponentShowcaseScreen(
                    darkTheme = darkTheme,
                    onDarkThemeChange = { darkTheme = it },
                    useDynamic = useDynamic,
                    onDynamicChange = { useDynamic = it }
                )
            }
        }
    }
}