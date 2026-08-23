package com.jmunoz.sec09.student.controller;

import com.jmunoz.sec09.student.model.Student;
import com.jmunoz.sec09.student.service.StudentService;
import com.jmunoz.sec09.student.stream.StudentStream;
import io.reactivex.rxjava3.core.Observable;

public class StudentController {

    private final StudentStream stream;

    public StudentController(StudentStream stream, StudentService service) {
        this.stream = stream;

        service.subscribeTo(stream.getStream()
                .flatMap(service::verifyStudent)
                // Con onErrorResumeNext(), si se llama en el servicio a onError(), se ejecutará
                // Observable.empty(), que es necesario para NO interrumpir el flujo (recupera el flujo)
                // verifyStudent() no llama a onError() y por eso no ha hecho falta añadir onErrorResumeNext() ahí.
                .flatMap(student -> service.validateLengthName(student)
                        .onErrorResumeNext(throwable -> {
                            System.out.println("Error: " + throwable.getMessage());
                            // Esto ejecuta el onComplete(), porque no deja de emitirse algo correcto (empty)
                            return Observable.empty();
                        })
                )
        );
    }

    // Méto-do que procesa las entradas (publish)
    public boolean processInput(String name, String ageInput) {
        try {
            int age = Integer.parseInt(ageInput);
            stream.publish(new Student(name, age));
            return true;
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public void finishInput() {
        stream.complete();
    }
}
