package com.jmunoz.sec09.student.view;

import com.jmunoz.sec09.student.controller.StudentController;

import java.util.Scanner;

public class StudentConsoleView {

    private final StudentController controller;
    private final Scanner scanner;

    public StudentConsoleView(StudentController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Si desea salir de la aplicación ingrese 'exit'");
        while (true) {
            System.out.println("Ingrese el nombre");
            String name = scanner.nextLine().trim();
            if (name.equalsIgnoreCase("exit")) {
                scanner.close();
                controller.finishInput();
                System.out.println("Fin...");
                break;
            }

            System.out.println("Ingrese la edad");
            String age = scanner.nextLine().trim();

            boolean ok = controller.processInput(name, age);

            if (!ok) {
                System.out.println("Edad inválida...");
            }
        }
    }
}
