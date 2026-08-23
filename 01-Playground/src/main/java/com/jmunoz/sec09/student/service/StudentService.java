package com.jmunoz.sec09.student.service;

import com.jmunoz.sec09.student.model.Student;
import io.reactivex.rxjava3.core.Observable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public void subscribeTo(Observable<Student> stream) {
        stream.subscribe(
                student -> {
                    System.out.println("Agregando estudiante..." + student);
                    students.add(student);
                },
                error -> System.out.println("Error en el stream: " + error.getMessage()),
                () -> {
                    System.out.println("Stream completo. Estudiantes cargados...");
                    students.forEach(System.out::println);
                    showStatistics();
                }
        );
    }

    private void showStatistics() {
        System.out.println("Estadísticas");
        System.out.println("Total: " + students.size());

        if (!students.isEmpty()) {
            double ageAverage = Optional.of(students.stream()
                            .collect(Collectors.averagingDouble(Student::age)))
                    .orElse(0.0);
            System.out.println("La media de edad de los estudiantes es: " + ageAverage);
        }
    }

    // Solo se emiten los estudiantes con edad mayor o igual a 18 años
    // y además transformamos su nombre a mayúsculas.
    public Observable<Student> verifyStudent(Student student) {
        return Observable.create(emitter -> {
            System.out.println("Verificando... " + student.name());

            // Esto simula un tiempo de computación.
            Thread.sleep(1000);

            if (student.age() >= 18) {
                emitter.onNext(new Student(student.name().toUpperCase(), student.age()));
            } else {
                System.out.println("Estudiante es menor de edad..." + student.name());
            }

            emitter.onComplete();
        });
    }

    public Observable<Student> validateLengthName(Student student) {
        return Observable.create(emitter -> {
            if (student.name().trim().length() >= 3) {
                emitter.onNext(student);
            } else {
                // En verifyStudent() lo hicimos solo mostrando un error en pantalla.
                // Aquí usamos onError().
                // Es importante indicar que el flujo no se puede interrumpir, es decir, se debe
                // ejecutar el emitter.onComplete().
                // Esto lo controlamos en el controlador!!
                emitter.onError(new IllegalArgumentException("Error en la longitud del nombre..."));
            }

            emitter.onComplete();
        });
    }
}
