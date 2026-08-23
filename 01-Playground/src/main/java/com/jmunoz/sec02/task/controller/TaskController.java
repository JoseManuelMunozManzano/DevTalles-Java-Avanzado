package com.jmunoz.sec02.task.controller;

import com.jmunoz.sec02.task.exception.TaskException;
import com.jmunoz.sec02.task.exception.TaskValidationException;
import com.jmunoz.sec02.task.model.Task;
import com.jmunoz.sec02.task.model.TaskRepository;

public class TaskController {

    // Es final para asegurar:
    //   Inmutabilidad, porque la referencia al repositorio no va a cambiar en el controlador.
    //   Seguridad, porque previere errores accidentales como asignar un nuevo repositorio en
    //       otro méto-do del controlador.
    //   Claridad, porque indica a otros desarrolladores del equipo que este repositorio es una
    //       dependencia esencial y constante para el controlador.
    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void addTask(String id, String title, String description, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, title, description, completed);
        var task = new Task(id, title, description, completed);
        this.taskRepository.save(task);
        System.out.println("La tarea fue agregada exitosamente");
    }

    public void removeTask(String id) throws TaskValidationException, TaskException {
        if (id == null || id.trim().isEmpty()) {
            throw new TaskValidationException("El id no puede estar vacío");
        }
        this.taskRepository.remove(id);
    }

    public void showTasks() throws TaskValidationException, TaskException {
        var tasks = this.taskRepository.findAll();

        if (tasks.isEmpty()) {
            throw new TaskValidationException("La lista no puede estar vacía");
        }

        tasks.forEach(System.out::println);
    }

    public void showCompletedTasks() throws TaskException {
        var completedTasks = this.taskRepository.findCompletedTasks();
        completedTasks.forEach(System.out::println);
    }

    public void showPendingTasks() throws TaskException {
        var pendingTasks = this.taskRepository.findPendingTasks();
        pendingTasks.forEach(System.out::println);
    }

    public void updateTask(String id, String title, String description, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, title, description, completed);
        var updateTask = new Task(id, title, description, completed);
        this.taskRepository.updateTask(updateTask);
    }

    public void updateTaskByCompleted(String id, Boolean completed) throws TaskValidationException, TaskException {
        validateTaskData(id, completed);
        this.taskRepository.updateTaskByCompleted(id, completed);
    }

    private void validateTaskData(String id, String title, String description, Boolean completed) throws TaskValidationException {
        if (id == null || id.trim().isEmpty()) {
            throw new TaskValidationException("El id no puede estar vacío");
        }

        if (title == null || title.trim().isEmpty()) {
            throw new TaskValidationException("El título no puede estar vacío");
        }

        if (description == null || description.trim().isEmpty()) {
            throw new TaskValidationException("La descripción no puede estar vacía");
        }

        if (completed == null) {
            throw new TaskValidationException("El estado no puede ser nulo");
        }
    }

    private void validateTaskData(String id, Boolean completed) throws TaskValidationException {
        if (id == null || id.trim().isEmpty()) {
            throw new TaskValidationException("El id no puede estar vacío");
        }

        if (completed == null) {
            throw new TaskValidationException("El estado no puede ser nulo");
        }
    }
}
