package ru.adev.rocksme.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import rocksme.core.resources.generated.resources.Res
import rocksme.core.resources.generated.resources.analysis_diary
import rocksme.core.resources.generated.resources.diary_health_comeback_tomorrow_description
import rocksme.core.resources.generated.resources.diary_health_comeback_tomorrow_title
import rocksme.core.resources.generated.resources.good
import ru.adev.rocksme.components.buttons.BlueButton
import ru.adev.rocksme.components.spacers.VSpacer
import ru.adev.rocksme.components.toolbar.Toolbar
import ru.adev.rocksme.icons.ArrowBack
import ru.adev.rocksme.icons.RocksMeIcons
import ru.adev.rocksme.theme.AppTheme

@Composable
internal fun ComeBackTomorrowContent(
    onBackClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = AppTheme.colors.background)
    ) {
        Toolbar(
            title = stringResource(Res.string.analysis_diary),
            navigationIcon = {
                IconButton(onClick = { onBackClick() }) {
                    Icon(
                        imageVector = RocksMeIcons.ArrowBack,
                        contentDescription = null
                    )
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(Res.string.diary_health_comeback_tomorrow_title),
                textAlign = TextAlign.Center,
                color = AppTheme.colors.textDark,
                style = AppTheme.typography.subtitle3
            )

            VSpacer(10.dp)

            Text(
                text = stringResource(Res.string.diary_health_comeback_tomorrow_description),
                textAlign = TextAlign.Center,
                color = AppTheme.colors.gray50,
                style = AppTheme.typography.body
            )

            VSpacer(32.dp)

            BlueButton(
                text = stringResource(Res.string.good),
                onClick = { onBackClick() }
            )
        }
    }
}