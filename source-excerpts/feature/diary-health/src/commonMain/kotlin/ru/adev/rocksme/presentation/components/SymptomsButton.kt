package ru.adev.rocksme.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import ru.adev.rocksme.extensions.rippleClickable
import ru.adev.rocksme.icons.Check
import ru.adev.rocksme.icons.RocksMeIcons
import ru.adev.rocksme.presentation.screens.main.models.QuestionnaireUiData
import ru.adev.rocksme.theme.AppTheme

@Composable
internal fun SymptomsButton(
    item: QuestionnaireUiData,
    onClick: (QuestionnaireUiData) -> Unit,
    modifier: Modifier = Modifier,
) {
    val animatedColor by animateColorAsState(
        targetValue = if (item.isSaved) {
            AppTheme.colors.primary
        } else {
            AppTheme.colors.pink
        }
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(41.dp)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        animatedColor,
                        AppTheme.colors.white
                    )
                ),
                shape = AppTheme.shapes.circle
            )
            .rippleClickable { onClick(item) }
            .padding(
                horizontal = 16.dp,
                vertical = 8.dp
            ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = item.name,
            color = AppTheme.colors.textWhite,
            style = AppTheme.typography.button
        )

        AnimatedVisibility(
            visible = item.isSaved,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Box(
                modifier = Modifier
                    .background(color = AppTheme.colors.success, shape = AppTheme.shapes.circle),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = RocksMeIcons.Check,
                    contentDescription = null,
                    tint = AppTheme.colors.white
                )
            }
        }
    }
}