package ru.adev.rocksme.presentation.components.dialog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import rocksme.core.resources.generated.resources.Res
import rocksme.core.resources.generated.resources.diary_health_result_critical_description
import rocksme.core.resources.generated.resources.diary_health_result_critical_recommendations
import rocksme.core.resources.generated.resources.diary_health_result_normal_description
import rocksme.core.resources.generated.resources.diary_health_result_not_normal_button_name
import rocksme.core.resources.generated.resources.diary_health_result_not_normal_description
import rocksme.core.resources.generated.resources.diary_health_result_not_normal_recommendations
import rocksme.core.resources.generated.resources.diary_health_result_problem_button_name
import rocksme.core.resources.generated.resources.diary_health_result_problem_description
import rocksme.core.resources.generated.resources.diary_health_result_problem_recommendations
import rocksme.core.resources.generated.resources.start_training
import ru.adev.rocksme.Constants
import ru.adev.rocksme.components.buttons.RocksMeButtonFilled
import ru.adev.rocksme.components.spacers.FillSpacer
import ru.adev.rocksme.components.spacers.VSpacer
import ru.adev.rocksme.domain.models.diary_helath.SymptomsDataEntity
import ru.adev.rocksme.icons.ArrowForward
import ru.adev.rocksme.icons.Close
import ru.adev.rocksme.icons.RocksMeIcons
import ru.adev.rocksme.models.enums.PriorityHealth
import ru.adev.rocksme.theme.AppTheme
import ru.adev.rocksme.theme.RocksMeAppTheme

@Composable
internal fun ResultDialog(
    symptomsDataEntity: SymptomsDataEntity,
    onDismissRequest: () -> Unit,
    onDismissWithResult: (PriorityHealth) -> Unit,
) {
    Dialog(
        onDismissRequest = {
            onDismissRequest()
        },
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
        )
    ) {
        Content(
            symptomsDataEntity = symptomsDataEntity,
            onDismissRequest = onDismissWithResult
        )
    }
}

@Composable
private fun Content(
    symptomsDataEntity: SymptomsDataEntity,
    onDismissRequest: (PriorityHealth) -> Unit,
) {
    val priority = symptomsDataEntity.finalPriority
    val firstDescription = getFirstDescriptionFromPriority(priority)
    val secondDescription = getSecondDescriptionFromPriority(priority)
    val mainColor = getMainColorFromPriority(priority)
    val buttonText = getButtonTextFromPriority(priority)

    Box(
        modifier = Modifier
            .background(color = AppTheme.colors.background2, shape = AppTheme.shapes.extraLarge)
    ) {
        Row(modifier = Modifier.padding(top = 4.dp, end = 6.dp)) {
            FillSpacer()

            IconButton(
                onClick = {
                    onDismissRequest(symptomsDataEntity.finalPriority)
                },
            ) {
                Icon(
                    imageVector = RocksMeIcons.Close,
                    contentDescription = null,
                    tint = AppTheme.colors.primary
                )
            }
        }

        Column(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = symptomsDataEntity.recommendation,
                textAlign = TextAlign.Center,
                color = AppTheme.colors.textDark,
                style = AppTheme.typography.subtitle3
            )

            VSpacer(10.dp)

            Text(
                text = firstDescription,
                textAlign = TextAlign.Center,
                color = AppTheme.colors.gray50,
                style = AppTheme.typography.body
            )

            if (priority != PriorityHealth.Normal) {
                VSpacer(16.dp)

                symptomsDataEntity.symptoms.forEach { symptom ->
                    Text(
                        text = symptom.textRu,
                        textAlign = TextAlign.Center,
                        color = mainColor,
                        style = AppTheme.typography.button
                    )

                    VSpacer(4.dp)
                }
            }

            if (secondDescription.isNotBlank()) {
                VSpacer(16.dp)

                Text(
                    text = secondDescription,
                    textAlign = TextAlign.Center,
                    color = AppTheme.colors.gray50,
                    style = AppTheme.typography.body
                )
            }

            if (buttonText.isNotBlank()) {
                VSpacer(32.dp)

                RocksMeButtonFilled(
                    text = buttonText,
                    modifier = Modifier,
                    textColor = AppTheme.colors.textWhite,
                    textColorDisabled = AppTheme.colors.gray5,
                    colorDefault = mainColor,
                    rippleColor = mainColor.copy(alpha = 0.2f),
                    colorDisabled = AppTheme.colors.gray50,
                    iconVector = RocksMeIcons.ArrowForward,
                    onClick = {
                        onDismissRequest(symptomsDataEntity.finalPriority)
                    }
                )
            }
        }
    }
}


@Composable
private fun getMainColorFromPriority(priority: PriorityHealth): Color {
    return when (priority) {
        PriorityHealth.Critical -> AppTheme.colors.error
        PriorityHealth.Danger -> AppTheme.colors.yellow
        PriorityHealth.Warning -> AppTheme.colors.purple
        PriorityHealth.Normal -> AppTheme.colors.primary
    }
}

@Composable
private fun getFirstDescriptionFromPriority(priority: PriorityHealth): String {
    return when (priority) {
        PriorityHealth.Critical -> stringResource(Res.string.diary_health_result_critical_description)
        PriorityHealth.Danger -> stringResource(Res.string.diary_health_result_problem_description)
        PriorityHealth.Warning -> stringResource(Res.string.diary_health_result_not_normal_description)
        PriorityHealth.Normal -> stringResource(Res.string.diary_health_result_normal_description)
    }
}

@Composable
private fun getSecondDescriptionFromPriority(priority: PriorityHealth): String {
    return when (priority) {
        PriorityHealth.Critical -> stringResource(Res.string.diary_health_result_critical_recommendations)
        PriorityHealth.Danger -> stringResource(Res.string.diary_health_result_problem_recommendations)
        PriorityHealth.Warning -> stringResource(Res.string.diary_health_result_not_normal_recommendations)
        PriorityHealth.Normal -> Constants.EMPTY_STRING
    }
}

@Composable
private fun getButtonTextFromPriority(priority: PriorityHealth): String {
    return when (priority) {
        PriorityHealth.Critical -> ""
        PriorityHealth.Danger -> stringResource(Res.string.diary_health_result_problem_button_name)
        PriorityHealth.Warning -> stringResource(Res.string.diary_health_result_not_normal_button_name)
        PriorityHealth.Normal -> stringResource(Res.string.start_training)
    }
}

@Composable
@Preview
private fun Preview() {
    RocksMeAppTheme {
        Content(
            symptomsDataEntity = SymptomsDataEntity(
                checkId = 1246,
                createdAt = "mea",
                finalPriority = PriorityHealth.Normal,
                recommendation = "У вас все хорошо сегодня!",
                symptoms = listOf()
            ),
            onDismissRequest = {}
        )
    }
}