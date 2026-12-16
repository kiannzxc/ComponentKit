package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class Status { Pending, Active, Done }

@Composable
fun StatusChip(
    status: Status,
    modifier: Modifier = Modifier
) {
    val container = when (status) {
        Status.Pending -> MaterialTheme.colorScheme.secondaryContainer
        Status.Active -> MaterialTheme.colorScheme.primaryContainer
        Status.Done -> MaterialTheme.colorScheme.tertiaryContainer
    }

    Surface(
        color = container,
        contentColor = contentColorFor(container),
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