package portfolio
import kotlin.test.*

class DiaryTest {
    @Test fun singleChoiceCancelAndSubmit() {
        val repo=InMemoryDiaryRepository()
        val c=DiaryController(repo)
        assertFalse(c.state.canSubmit)
        c.dispatch(Event.Open("energy")); c.dispatch(Event.Toggle("low")); c.dispatch(Event.Toggle("high")); c.dispatch(Event.Accept)
        assertEquals(setOf("high"),c.state.answers["energy"])
        c.dispatch(Event.Open("energy"));c.dispatch(Event.Toggle("normal"));c.dispatch(Event.Cancel)
        assertEquals(setOf("high"),c.state.answers["energy"])
        c.dispatch(Event.Submit)
        assertTrue(c.state.completed);assertTrue(c.state.showResult)
        assertEquals(setOf("high"),repo.today()!!.answers["energy"])
        c.dispatch(Event.DismissResult);assertFalse(c.state.showResult)
        assertTrue(DiaryController(repo).state.completed)
    }
    @Test fun multipleChoicesAndInvalidInputs() {
        val c=DiaryController(InMemoryDiaryRepository())
        c.dispatch(Event.Open("notes"));c.dispatch(Event.Toggle("calm"));c.dispatch(Event.Toggle("stress"));c.dispatch(Event.Toggle("invalid"));c.dispatch(Event.Toggle("stress"))
        c.dispatch(Event.Accept)
        assertEquals(setOf("calm"),c.state.answers["notes"])
    }
}
