package com.example.componentkit.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class Status { Pending, Active, Done }

@Composable
fun StatusChip(
    status: Status,
    modifier: Modifier = Modifier
) {
    val targetContainer = when (status) {
        Status.Pending -> MaterialTheme.colorScheme.secondaryContainer
        Status.Active -> MaterialTheme.colorScheme.primaryContainer
        Status.Done -> MaterialTheme.colorScheme.tertiaryContainer
    }
    val container by animateColorAsState(
        targetValue = targetContainer,
        label = "statusContainer"
    )

    Surface(
        color = container,
        contentColor = contentColorFor(targetContainer),
        shape = CircleShape,
        modifier = modifier
    ) {
        Text(
            text = status.name,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}