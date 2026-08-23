package com.jmunoz.sec02.task.view;

import com.jmunoz.sec02.task.controller.TaskController;
import com.jmunoz.sec02.task.exception.TaskException;
import com.jmunoz.sec02.task.exception.TaskValidationException;
import com.jmunoz.sec02.task.model.Task;

import java.util.Scanner;

public class TaskView {
    private final TaskController taskController;
    private final Scanner scanner;

    public TaskView(TaskController taskController) {
        this.taskController = taskController;
        this.scanner = new Scanner(System.in);
    }

    public void showMenu() {
        while (true) {
            System.out.println("\nGestión de Tareas");
            System.out.println("1. Agregar Tarea");
            System.out.println("2. Eliminar Tarea");
            System.out.println("3. Actualizar Tarea");
            System.out.println("4. Mostrar Tareas");
            System.out.println("5. Completar Tarea");
            System.out.println("6. Salir");
            System.out.println("Seleccione una opción");

            String option = scanner.nextLine();
            switch (option) {
                case "1" -> addTaskView();
                case "2" -> removeTaskView();
                case "3" -> updateTaskView();
                case "4" -> showTaskView();
                case "5" -> completeTaskView();
                case "6" -> {
                    System.out.println("Saliendo del sistema");
                    return;
                }
                default -> System.out.println("Opción inválida. Intente nuevamente");
            }
        }
    }

    public void addTaskView() {
        try {
            var task = getTaskInput();
            taskController.addTask(task.id(), task.title(), task.description(), task.completed());
            System.out.println("Tarea agregada correctamente");
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void removeTaskView() {
        try {
            System.out.println("Ingrese el ID a eliminar");
            String id = scanner.nextLine();
            this.taskController.removeTask(id);
            System.out.println("Tarea eliminada correctamente");
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void showTaskView() {
        String typeOfTask;
        do {
            System.out.println("¿Quiere mostrar todas las tareas (T), solo las completadas (C) o solo las pendientes (P): ");
            typeOfTask = scanner.nextLine();
            if (!typeOfTask.matches("[CTPctp]")) {
                System.out.println("Indique T (todas), C (completadas) o P (pendientes)");
            }
        } while (!typeOfTask.matches("[CTPctp]"));

        try {
            if (typeOfTask.equalsIgnoreCase("T")) {
                System.out.println("\nLa lista de Tareas");
                this.taskController.showTasks();
            } else if (typeOfTask.equalsIgnoreCase("C")) {
                System.out.println("\nLa lista de Tareas Completadas");
                this.taskController.showCompletedTasks();
            } else {
                System.out.println("\nLa lista de Tareas Pendientes");
                this.taskController.showPendingTasks();
            }
        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void updateTaskView() {
        try {
            var task = getTaskInput();
            taskController.updateTask(task.id(), task.title(), task.description(), task.completed());
            System.out.println("Tarea actualizada correctamente");

        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    public void completeTaskView() {
        try {
            String id = getTaskId();
            Boolean completed = isTaskCompleted();
            taskController.updateTaskByCompleted(id, completed);
            System.out.println("Estado de la tarea actualizado correctamente");

        } catch (TaskValidationException | TaskException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado. Contacte con el soporte");
            e.printStackTrace();
        }
    }

    private Task getTaskInput() throws TaskValidationException {
        String id = getTaskId();

        String title;
        do {
            System.out.println("Ingrese el Título");
            title = scanner.nextLine();
            if (title.isEmpty()) {
                System.out.println("El título no puede estar vacío");
            }
        } while (title.isEmpty());

        String description;
        do {
            System.out.println("Ingrese la descripción");
            description = scanner.nextLine();
            if (description.isEmpty()) {
                System.out.println("La descripción no puede estar vacía");
            }
        } while (description.isEmpty());

        Boolean completed = isTaskCompleted();
        return new Task(id, title, description, completed);
    }

    private String getTaskId() {
        String id;
        do {
            System.out.println("Ingresar ID");
            id = scanner.nextLine();
            if (id.isEmpty()) {
                System.out.println("El id no puede estar vacío");
            }
        } while (id.isEmpty());

        return id;
    }

    private Boolean isTaskCompleted() {
        Boolean completed = null;
        while (completed == null) {
            System.out.println("¿Está completada? true/false");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("true")) {
                completed = true;
            } else if (input.equals("false")) {
                completed = false;
            } else {
                System.out.println("El valor ingresado no es correcto. Ingrese 'true' o 'false'");
            }
        }
        return completed;
    }
}
