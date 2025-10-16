package todo

import kotlin.system.measureTimeMillis

fun main() {
    val repo = TodoRepository()

    val time = measureTimeMillis {
        while (true) {
            println("\nTODO APP")
            println("1. Add task")
            println("2. Mark task done")
            println("3. Delete task")
            println("4. Show tasks (All/Active/Done)")
            println("5. Change task priority")
            println("6. Exit")

            when (readLine()?.trim()) {
                "1" -> {
                    print("Enter task: ")
                    val text = readLine().orEmpty()

                    println("Select priority: 1=LOW, 2=NORMAL, 3=HIGH")
                    val priority = when (readLine()?.trim()) {
                        "1" -> Priority.LOW
                        "2" -> Priority.NORMAL
                        "3" -> Priority.HIGH
                        else -> Priority.NORMAL
                    }

                    val todo = repo.addTask(text, priority)
                    println("Added: $todo")
                }
                "2" -> {
                    print("Enter task ID: ")
                    val id = readLine()?.toIntOrNull()
                    if (id != null) repo.markDone(id) else println("Invalid ID")
                }
                "3" -> {
                    print("Enter task ID: ")
                    val id = readLine()?.toIntOrNull()
                    if (id != null) repo.deleteTask(id) else println("Invalid ID")
                }
                "4" -> {
                    println("Choose filter: 1=ALL, 2=ACTIVE, 3=DONE")
                    val filter = when (readLine()) {
                        "1" -> Filter.ALL
                        "2" -> Filter.ACTIVE
                        "3" -> Filter.DONE
                        else -> Filter.ALL
                    }
                    repo.filterTasks(filter).forEach { println(it) }
                }
                "5" -> {
                    print("Enter task ID to change priority: ")
                    val id = readLine()?.toIntOrNull()
                    if (id != null) {
                        println("Select new priority: 1=LOW, 2=NORMAL, 3=HIGH")
                        val newPriority = when (readLine()?.trim()) {
                            "1" -> Priority.LOW
                            "2" -> Priority.NORMAL
                            "3" -> Priority.HIGH
                            else -> {
                                println("Invalid choice, keeping current priority")
                                null
                            }
                        }
                        if (newPriority != null) {
                            val changed = repo.changePriority(id, newPriority)
                            println(if (changed) "Priority updated." else "Task not found.")
                        }
                    } else {
                        println("Invalid ID")
                    }
                }
                "6" -> break
                else -> println("Invalid choice")
            }
        }
    }

    println("Program finished. ${repo.countTotal()} tasks total, ${repo.countDone()} done.")
    println("Execution took ${time}ms")
}
