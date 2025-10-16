package todo

class TodoRepository {
    private val tasks = mutableListOf<Todo>()
    private var nextId = 1

    fun addTask(text: String, priority: Priority = Priority.NORMAL): Todo {
        require(text.isNotBlank()) { "Task cannot be empty" }
        val todo = Todo(nextId++, text, false, priority)
        tasks.add(todo)
        return todo
    }

    fun markDone(id: Int): Boolean =
        tasks.indexOfFirst { it.id == id }
            .takeIf { it >= 0 }
            ?.let { idx ->
                tasks[idx] = tasks[idx].copy(isDone = true)
                true
            } ?: false

    fun deleteTask(id: Int): Boolean =
        tasks.removeIf { it.id == id }

    fun filterTasks(filter: Filter): List<Todo> = when (filter) {
        Filter.ALL -> tasks.toList()
        Filter.ACTIVE -> tasks.filter { !it.isDone }
        Filter.DONE -> tasks.filter { it.isDone }
    }

    fun changePriority(id: Int, newPriority: Priority): Boolean {
        val index = tasks.indexOfFirst { it.id == id }
        return if (index >= 0) {
            tasks[index] = tasks[index].copy(priority = newPriority)
            true
        } else {
            false
        }
    }


    fun countDone() = tasks.count { it.isDone }
    fun countTotal() = tasks.size
}

enum class Filter { ALL, ACTIVE, DONE }
