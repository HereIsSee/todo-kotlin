// Tests
package todo

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class TodoRepositoryTest {

    private lateinit var repo: TodoRepository

    @BeforeEach
    fun setup() {
        repo = TodoRepository()
    }

    @Test
    fun `addTask should add a new task`() {
        val todo = repo.addTask("Write tests")
        assertEquals(1, repo.countTotal())
        assertEquals("Write tests", todo.text)
        assertFalse(todo.isDone)
    }

    @Test
    fun `addTask should throw exception for blank text`() {
        val exception = assertThrows(IllegalArgumentException::class.java) {
            repo.addTask("  ")
        }
        assertEquals("Task cannot be empty", exception.message)
    }

    @Test
    fun `markDone should set task as done`() {
        val todo = repo.addTask("Finish homework")
        val result = repo.markDone(todo.id)
        assertTrue(result)
        assertEquals(1, repo.countDone())
    }

    @Test
    fun `markDone should return false for invalid id`() {
        val result = repo.markDone(999)
        assertFalse(result)
    }

    @Test
    fun `deleteTask should remove a task`() {
        val todo = repo.addTask("Buy milk")
        val deleted = repo.deleteTask(todo.id)
        assertTrue(deleted)
        assertEquals(0, repo.countTotal())
    }

    @Test
    fun `deleteTask should return false for non-existent id`() {
        val deleted = repo.deleteTask(42)
        assertFalse(deleted)
    }

    @Test
    fun `filterTasks should return only done tasks`() {
        val t1 = repo.addTask("Task 1")
        val t2 = repo.addTask("Task 2")
        repo.markDone(t1.id)

        val doneTasks = repo.filterTasks(Filter.DONE)
        assertEquals(1, doneTasks.size)
        assertTrue(doneTasks.first().isDone)
    }

    @Test
    fun `filterTasks should return only active tasks`() {
        val t1 = repo.addTask("Task 1")
        val t2 = repo.addTask("Task 2")
        repo.markDone(t2.id)

        val activeTasks = repo.filterTasks(Filter.ACTIVE)
        assertEquals(1, activeTasks.size)
        assertFalse(activeTasks.first().isDone)
    }

    @Test
    fun `changePriority should update priority`() {
        val todo = repo.addTask("Important", Priority.LOW)
        val changed = repo.changePriority(todo.id, Priority.HIGH)
        assertTrue(changed)

        val all = repo.filterTasks(Filter.ALL)
        assertEquals(Priority.HIGH, all.first().priority)
    }

    @Test
    fun `changePriority should return false for missing id`() {
        val changed = repo.changePriority(999, Priority.HIGH)
        assertFalse(changed)
    }
}
