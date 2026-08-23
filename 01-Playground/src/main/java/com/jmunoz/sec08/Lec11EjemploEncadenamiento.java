package com.jmunoz.sec08;

import io.reactivex.rxjava3.core.Observable;

// Vemos la diferencia entre map y flatMap.
public class Lec11EjemploEncadenamiento {
    static void main() {
        record Student(String name, int age) {}

        Observable<Student> studentObservable = Observable.just(
            new Student("Mario", 13),
            new Student("Juan", 33),
            new Student("Estela", 43)
        );

        // Mayores de 21 años, mostrar el nombre en Mayúscula.
        // Uso de map
//        studentObservable
//                .filter(student -> student.age > 21)
//                .map(student -> student.name.toUpperCase())
//                .subscribe(System.out::println);

        // Vamos a trabajar con la materia.
        // Uso de flatMap
        studentObservable
                .filter(student -> student.age > 21)
                // Este map nos devuelve un Observable<Observable<String>>
                // Eso es porque envuelve en un Observable el tipo de datos que nosotros le pedimos que envuelva.
//                .map(student -> getSubjectsPerStudent(student.name))
                // Con flatMap aplanamos el Observable externo, obteniendo solo un Observable<String>.
                .flatMap(student -> getSubjectsPerStudent(student.name))
                .subscribe(
                        s -> System.out.println("Materia: " + s),
                        error -> System.out.println(error.getMessage()),
                        () -> System.out.println("Fin")
                );
    }

    public static Observable<String> getSubjectsPerStudent(String name) {
        if (name.equalsIgnoreCase("Juan")) {
            return Observable.just("Programación 3", "Lenguaje");
        }
        return Observable.empty();
    }
}
