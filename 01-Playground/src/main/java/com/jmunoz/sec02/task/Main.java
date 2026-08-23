package com.jmunoz.sec02.task;

import com.jmunoz.sec02.task.controller.TaskController;
import com.jmunoz.sec02.task.model.TaskRepository;
import com.jmunoz.sec02.task.view.TaskView;

public class Main {

    static void main() {
        TaskRepository repository = new TaskRepository();
        TaskController controller = new TaskController(repository);
        TaskView view = new TaskView(controller);

        view.showMenu();
    }
}
