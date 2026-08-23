package com.jmunoz.sec06.runnable;

// Vemos la segunda manera de crear un hilo, que es implementando la
// interface `Runnable` y sobreescribiendo el méto-do run()
public class Lec01EjemploRunnable implements Runnable {

    private String name;

    public Lec01EjemploRunnable(String name) {
        this.name = name;
    }

    // El código asociado a nuestro hilo se codifica dentro de este méto-do.
    // Cuando se ejecuta el hilo se ejecuta lo que haya aquí dentro.
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(name + " Mensaje: " + i + " Ejecutándo en: " + Thread.currentThread().getName());

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void main() {
        // Creamos un par de hilos.
        // Esta es la única diferencia en el main() para crear hilos con respecto a sec06.thread.Lec01EjemploThread
        Thread thread1 = new Thread(new Lec01EjemploRunnable("Tarea A"));
        Thread thread2 = new Thread(new Lec01EjemploRunnable("Tarea B"));

        // Recordar: Para ejecutar el hilo, tenemos que llamar al méto-do start()
        //      Esto a su vez acaba llamando al méto-do run()
        // Pero, si en vez de llamar al méto-do start(), aquí llamamos al méto-do run()
        // entonces se ejecutan de manera bloqueante (vamos, que no habríamos hecho nada)
        thread1.start();
        thread2.start();

        System.out.println("Fin del hilo principal");
    }
}
