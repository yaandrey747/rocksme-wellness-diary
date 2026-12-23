package portfolio

/** Fictional fixture and local repository, intentionally independent of the original backend. */
data class Choice(val id: String, val label: String)
data class Category(val id: String, val label: String, val single: Boolean, val choices: List<Choice>)
data class Entry(val answers: Map<String, Set<String>>)
interface DiaryRepository {
    fun categories(): List<Category>
    fun today(): Entry?
    fun save(entry: Entry)
}
class InMemoryDiaryRepository : DiaryRepository {
    private var entry: Entry? = null
    override fun categories() = listOf(
        Category("energy", "Энергия", true, listOf(Choice("low","Низкая"), Choice("normal","Обычная"), Choice("high","Высокая"))),
        Category("sleep","Сон",true,listOf(Choice("rested","Выспался"),Choice("tired","Не выспался"))),
        Category("notes","Самочувствие",false,listOf(Choice("calm","Спокойствие"),Choice("stress","Напряжение"),Choice("soreness","Усталость"),Choice("good","Хорошее настроение")))
    )
    override fun today() = entry
    override fun save(entry: Entry) { this.entry = entry.copy(answers = entry.answers.mapValues { it.value.toSet() }) }
}
data class DiaryState(
    val categories: List<Category>,
    val answers: Map<String,Set<String>> = emptyMap(),
    val editing: String? = null,
    val draft: Set<String> = emptySet(),
    val completed: Boolean = false,
    val showResult: Boolean = false
) {
    val canSubmit get() = !completed && answers.values.any { it.isNotEmpty() } && editing == null
}
sealed interface Event {
    data class Open(val id:String): Event
    data class Toggle(val id:String): Event
    data object Cancel: Event
    data object Accept: Event
    data object Submit: Event
    data object DismissResult: Event
}
class DiaryController(private val repo: DiaryRepository) {
    var state = DiaryState(repo.categories(), repo.today()?.answers.orEmpty(), completed=repo.today()!=null)
        private set
    fun dispatch(event: Event) {
        if (state.completed && event != Event.DismissResult) return
        val s=state
        state=when(event) {
            is Event.Open -> if(s.categories.any{it.id==event.id}) s.copy(editing=event.id,draft=s.answers[event.id].orEmpty()) else s
            is Event.Toggle -> {
                val category=s.categories.firstOrNull{it.id==s.editing}
                if(category==null || category.choices.none{it.id==event.id}) s
                else s.copy(draft=if(category.single) setOf(event.id) else if(event.id in s.draft) s.draft-event.id else s.draft+event.id)
            }
            Event.Cancel -> s.copy(editing=null,draft=emptySet())
            Event.Accept -> if(s.editing==null) s else s.copy(answers=s.answers+(s.editing to s.draft),editing=null,draft=emptySet())
            Event.Submit -> if(!s.canSubmit) s else {
                repo.save(Entry(s.answers))
                s.copy(completed=true,showResult=true)
            }
            Event.DismissResult -> s.copy(showResult=false)
        }
    }
}
