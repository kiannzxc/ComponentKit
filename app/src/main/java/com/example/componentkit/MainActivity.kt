package com.example.componentkit

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitButtonStyle
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.Status
import com.example.componentkit.ui.components.StatusChip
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
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ComponentShowcaseScreen(
                        darkTheme = darkTheme,
                        onDarkThemeChange = { darkTheme = it },
                        useDynamic = useDynamic,
                        onUseDynamicChange = { useDynamic = it },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
private fun ComponentShowcaseScreen(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    useDynamic: Boolean,
    onUseDynamicChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var cardExpanded by rememberSaveable { mutableStateOf(false) }
    var status by rememberSaveable { mutableStateOf(Status.Pending) }

    val errorMessage = if (name.length > 20) "Maximum 20 characters" else null

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Component Kit",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Dark Theme", style = MaterialTheme.typography.bodyLarge)
            Switch(checked = darkTheme, onCheckedChange = onDarkThemeChange)
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Dynamic Color", style = MaterialTheme.typography.bodyLarge)
                Switch(checked = useDynamic, onCheckedChange = onUseDynamicChange)
            }
        }

        KitTextField(
            value = name,
            onValueChange = { name = it },
            label = "Task title",
            errorMessage = errorMessage
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            KitButton(
                text = "Cycle Status",
                onClick = {
                    status = when (status) {
                        Status.Pending -> Status.Active
                        Status.Active -> Status.Done
                        Status.Done -> Status.Pending
                    }
                }
            )
            KitButton(
                text = "Reset",
                style = KitButtonStyle.Outlined,
                onClick = {
                    name = ""
                    status = Status.Pending
                }
            )
        }

        KitCard(
            title = name.ifBlank { "Sample Task Card" },
            subtitle = "Tap card to toggle details",
            expanded = cardExpanded,
            onExpandedChange = { cardExpanded = it },
            trailing = {
                AnimatedContent(targetState = status, label = "statusChipAnim") { currentStatus ->
                    StatusChip(status = currentStatus)
                }
            }
        ) {
            Text(
                text = "Expanded details animated smoothly with AnimatedVisibility.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}