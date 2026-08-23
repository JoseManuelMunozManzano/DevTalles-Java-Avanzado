package com.jmunoz.sec02.task.model;

import com.jmunoz.sec02.task.exception.TaskException;
import com.jmunoz.sec02.task.persistence.TaskPersistence;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    List<Task> tasks;

    public TaskRepository() {
        tasks = TaskPersistence.loadTasks();
    }

    public void save(Task task) throws TaskException {
        if (task == null) {
            throw new TaskException("La tarea no puede ser nula");
        }

        // Sobreescribimos en la clase Task los métodos equals() y hashCode() para poder
        // usar contains de forma correcta.
        if (tasks.contains(task)) {
            throw new TaskException("La tarea ya existe en nuestra BD");
        }

        tasks.add(task);
        TaskPersistence.saveTasks(tasks);
    }

    public Task findById(String id) {
        return tasks.stream().filter(task -> task.id().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public void remove(String id) throws TaskException {
        var task = findById(id);
        if (task == null) {
            throw new TaskException("La tarea no puede ser nula");
        }
        tasks.remove(task);
        TaskPersistence.saveTasks(tasks);
    }

    public void remove(Task task) throws TaskException {
        if (task == null) {
            throw new TaskException("La tarea no puede ser nula");
        }

        // Sobreescribimos en la clase Task los métodos equals() y hashCode() para poder
        // usar contains de forma correcta.
        if (!tasks.contains(task)) {
            throw new TaskException("La tarea no existe en la lista");
        }
        tasks.remove(task);
        TaskPersistence.saveTasks(tasks);
    }

    public List<Task> findAll() throws TaskException {
        if (tasks.isEmpty()) {
            throw new TaskException("La lista está vacía");
        }
        return tasks;
    }

    public List<Task> findCompletedTasks() throws TaskException {
        var completedTasks = tasks.stream().filter(Task::completed).toList();
        if (completedTasks.isEmpty()) {
            throw new TaskException("No hay tareas completadas");
        }

        return completedTasks;
    }

    public List<Task> findPendingTasks() throws TaskException {
        var pendingTasks = tasks.stream().filter(t -> !t.completed()).toList();
        if (pendingTasks.isEmpty()) {
            throw new TaskException("No hay tareas pendientes");
        }

        return pendingTasks;
    }

    public int findIndexById(String id) {
        return tasks.indexOf(findById(id));
    }

    public void updateTask(Task updatedTask) throws TaskException {
        if (updatedTask == null) {
            throw new TaskException("La tarea no puede ser nula");
        }
        var index = findIndexById(updatedTask.id());
        if (index == -1) {
            throw new TaskException("El índice no es válido");
        }
        tasks.set(index, updatedTask);
        TaskPersistence.saveTasks(tasks);
    }

    public void updateTaskByCompleted(String id, Boolean completed) throws TaskException {
        var index = findIndexById(id);
        if (index == -1) {
            throw new TaskException("El índice no es válido");
        }

        var task = tasks.get(index);
        var newTask = new Task(task.id(), task.title(), task.description(), completed);

        tasks.set(index, newTask);
        TaskPersistence.saveTasks(tasks);
    }
}
