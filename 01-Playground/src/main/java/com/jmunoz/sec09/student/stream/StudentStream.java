package com.jmunoz.sec09.student.stream;

import com.jmunoz.sec09.student.model.Student;
import io.reactivex.rxjava3.subjects.PublishSubject;
import io.reactivex.rxjava3.subjects.Subject;

public class StudentStream {

    // Un Subject es tanto un Observable (emite datos) como un Observer (recibe datos).
    // Es un puente, porque recibe datos y los transmite a los Observers que estén escuchando.
    //
    // PublishSubject puede emitir datos y recibirlos, pero no es una lista, en el sentido
    // de que los datos no quedan almacenados, en este caso, en studentSubject.
    // Si nos suscribimos tarde, los datos ya emitidos los perdimos.
    //
    // El méto-do toSerialized() sirve para lo siguiente.
    // En una app, podemos tener varios hilos. Si varios hilos intentan emitir datos al mismo tiempo,
    // los resultados van a ser erróneos. Con toSerialized() hacemos que el Subject sea seguro (thread safe)
    // para usarse desde varios hilos. Sería como un organizador del tránsito de lo que se va a emitir.
    private final Subject<Student> studentSubject = PublishSubject.<Student>create().toSerialized();

    public void publish(Student student) {
        studentSubject.onNext(student);
    }

    public Subject<Student> getStream() {
        return studentSubject;
    }

    public void complete() {
        studentSubject.onComplete();
    }

    public void error(Throwable throwable) {
        studentSubject.onError(throwable);
    }
}
