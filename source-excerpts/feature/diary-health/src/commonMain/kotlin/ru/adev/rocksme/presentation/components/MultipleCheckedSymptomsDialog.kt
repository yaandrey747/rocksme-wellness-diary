package ru.adev.rocksme.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import org.jetbrains.compose.resources.stringResource
import rocksme.core.resources.generated.resources.Res
import rocksme.core.resources.generated.resources.save
import ru.adev.rocksme.components.buttons.BlueButton
import ru.adev.rocksme.components.buttons.CloseButton
import ru.adev.rocksme.components.chips.ChipGroup
import ru.adev.rocksme.components.chips.WhiteChip
import ru.adev.rocksme.models.name
import ru.adev.rocksme.presentation.screens.main.models.DiaryHealthEvent
import ru.adev.rocksme.presentation.screens.main.models.QuestionnaireUiData
import ru.adev.rocksme.theme.AppTheme

@Composable
internal fun MultipleCheckedSymptomsDialog(
    questionnaireUiData: QuestionnaireUiData,
    eventHandler: (DiaryHealthEvent) -> Unit
) {
    var items by remember(questionnaireUiData.items) {
        mutableStateOf(questionnaireUiData.items)
    }

    Dialog(onDismissRequest = { eventHandler(DiaryHealthEvent.OnDismissDialog) }) {
        Box(
            modifier = Modifier
                .widthIn(min = 328.dp)
                .wrapContentHeight()
                .background(
                    color = AppTheme.colors.white,
                    shape = AppTheme.shapes.extraLarge
                )
        ) {
            CloseButton(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 8.dp, end = 16.dp),
            ) { eventHandler(DiaryHealthEvent.OnDismissDialog) }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp, horizontal = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = questionnaireUiData.name,
                    style = MaterialTheme.typography.titleMedium
                )

                if (questionnaireUiData.symptomCategory.description.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = questionnaireUiData.symptomCategory.description,
                        color = AppTheme.colors.gray50,
                        textAlign = TextAlign.Center,
                        style = AppTheme.typography.body
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                ChipGroup {
                    items.forEachIndexed { indexChip, chipData ->
                        WhiteChip(
                            text = chipData.name,
                            selected = chipData.isSelected
                        ) {
                            items = items.mapIndexed { indexNewChip, newChipData ->
                                newChipData.copy(
                                    isSelected = if (indexChip == 0) {
                                        if (chipData.id == newChipData.id) {
                                            it
                                        } else {
                                            false
                                        }
                                    } else {
                                        when {
                                            indexNewChip == 0 -> false
                                            chipData.id == newChipData.id -> it
                                            else -> newChipData.isSelected
                                        }
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                BlueButton(text = stringResource(Res.string.save)) {
                    eventHandler(
                        DiaryHealthEvent.SaveButtonClick(
                            symptomCategory = questionnaireUiData.symptomCategory,
                            chips = items
                        )
                    )
                }
            }
        }
    }
}