package portfolio

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun DiaryScreen(repository: DiaryRepository) {
    val controller=remember(repository){ DiaryController(repository) }
    var state by remember(controller){ mutableStateOf(controller.state) }
    fun dispatch(e: Event) { controller.dispatch(e); state=controller.state }
    MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF315DFB),surface=Color(0xFFF9FAFF))) {
        Surface(modifier=Modifier.fillMaxSize()) {
            Column(modifier=Modifier.fillMaxSize().padding(24.dp), verticalArrangement=Arrangement.spacedBy(16.dp)) {
                Text("Дневник самочувствия", style=MaterialTheme.typography.headlineSmall)
                Text("Демонстрационные данные · не медицинская рекомендация")
                if(state.completed) {
                    Text("Запись на сегодня сохранена в этой сессии.",style=MaterialTheme.typography.titleLarge)
                } else {
                    Text("Отметьте, как вы себя чувствуете")
                    LazyColumn(modifier=Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(12.dp)) {
                        items(state.categories,key={it.id}) { category ->
                            OutlinedButton(onClick={dispatch(Event.Open(category.id))},modifier=Modifier.fillMaxWidth()) {
                                Text(category.label)
                                Spacer(Modifier.weight(1f))
                                Text(if(state.answers[category.id].isNullOrEmpty()) "Выбрать" else "✓")
                            }
                        }
                    }
                    Button(onClick={dispatch(Event.Submit)},enabled=state.canSubmit,modifier=Modifier.fillMaxWidth()){Text("Сохранить запись")}
                }
            }
        }
        state.categories.firstOrNull{it.id==state.editing}?.let { category ->
            AlertDialog(onDismissRequest={dispatch(Event.Cancel)}, title={Text(category.label)},text={
                Column(verticalArrangement=Arrangement.spacedBy(8.dp)){
                    category.choices.forEach { choice ->
                        FilterChip(selected=choice.id in state.draft,onClick={ dispatch(Event.Toggle(choice.id)) },label={Text(choice.label)})
                    }
                }
            },confirmButton={TextButton(onClick={dispatch(Event.Accept)}){Text("Готово")}},dismissButton={TextButton(onClick={dispatch(Event.Cancel)}){Text("Отмена")}})
        }
        if(state.showResult) AlertDialog(onDismissRequest={dispatch(Event.DismissResult)},title={Text("Дневник заполнен")},text={Text("Вы отметили ${state.answers.values.sumOf { it.size }} значений. Данные не отправляются.")},confirmButton={TextButton(onClick={dispatch(Event.DismissResult)}){Text("Закрыть")}})
    }
}
