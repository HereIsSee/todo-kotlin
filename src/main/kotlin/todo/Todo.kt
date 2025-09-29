package todo

data class Todo(
    val id: Int,
    val text: String,
    val isDone: Boolean = false,
    val priority: Priority = Priority.NORMAL
)

enum class Priority { LOW, NORMAL, HIGH }
