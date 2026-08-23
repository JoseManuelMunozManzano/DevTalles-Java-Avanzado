package com.jmunoz.sec09;

import com.jmunoz.sec09.student.controller.StudentController;
import com.jmunoz.sec09.student.model.Student;
import com.jmunoz.sec09.student.service.StudentService;
import com.jmunoz.sec09.student.stream.StudentStream;
import com.jmunoz.sec09.student.view.StudentConsoleView;

public class App {
    static void main() {
        StudentStream stream = new StudentStream();

        // Esto queda como ejemplo de uso de la app sin pasar por la view.
//        stream.getStream().subscribe(
//                item -> System.out.println(item),
//                error -> System.out.println(error.getMessage()),
//                () -> System.out.println("Fin")
//        );
//
//        stream.publish(new Student("José", 48));
//        stream.publish(new Student("Adri", 45));
//
//        // Una vez hecho complete() no podemos emitir nada más.
//        stream.complete();

        // App usando la view.
        StudentService studentService = new StudentService();
        StudentController studentController = new StudentController(stream, studentService);
        StudentConsoleView view = new StudentConsoleView(studentController);
        view.start();
    }
}
