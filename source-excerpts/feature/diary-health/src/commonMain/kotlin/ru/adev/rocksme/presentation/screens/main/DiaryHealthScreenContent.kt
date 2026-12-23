package ru.adev.rocksme.presentation.screens.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import rocksme.core.resources.generated.resources.Res
import rocksme.core.resources.generated.resources.analysis
import rocksme.core.resources.generated.resources.analysis_diary
import ru.adev.rocksme.components.buttons.BlueButton
import ru.adev.rocksme.components.toolbar.Toolbar
import ru.adev.rocksme.extensions.bottomNavigationPadding
import ru.adev.rocksme.icons.ArrowBack
import ru.adev.rocksme.icons.Check
import ru.adev.rocksme.icons.RocksMeIcons
import ru.adev.rocksme.presentation.components.SymptomsButton
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthEvent
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthScreenState
import ru.adev.rocksme.theme.AppTheme

@Composable
internal fun DiaryHealthContent(
    state: DiaryHealthScreenState,
    eventHandler: (DiaryHealthEvent) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = AppTheme.colors.background)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Toolbar(
                title = stringResource(Res.string.analysis_diary),
                navigationIcon = {
                    IconButton(onClick = { eventHandler(DiaryHealthEvent.OnBackPressedClick) }) {
                        Icon(
                            imageVector = RocksMeIcons.ArrowBack,
                            contentDescription = null
                        )
                    }
                }
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                LazyColumn(
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 20.dp,
                        bottom = 100.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(state.questionnaireUiData) { item ->
                        SymptomsButton(
                            item = item,
                            onClick = { eventHandler(DiaryHealthEvent.SymptomsCategoryClick(it)) }
                        )
                    }
                }

                BlueButton(
                    text = stringResource(Res.string.analysis),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .bottomNavigationPadding()
                        .padding(bottom = 40.dp)
                        .align(Alignment.BottomCenter),
                    isLoading = state.isLoading,
                    isEnabled = state.isEnabledButton
                ) {
                    eventHandler(DiaryHealthEvent.AnalysisOnClick)
                }
            }
        }
    }
}

@Composable
private fun TappedView(
    modifier: Modifier,
    isChecked: Boolean,
    onClick: () -> Unit
) {
    if (isChecked) {
        IconButton(
            onClick = onClick,
            modifier = modifier
                .size(48.dp)
                .clip(CircleShape)
        ) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .background(
                        color = AppTheme.colors.success,
                        shape = CircleShape
                    )
            ) {
                Icon(
                    imageVector = RocksMeIcons.Check,
                    contentDescription = null,
                    tint = AppTheme.colors.white
                )
            }

        }
    } else {
        Box(
            modifier = modifier
                .size(48.dp)
                .clip(CircleShape)
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(16.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape
                    )
            )
        }
    }
}