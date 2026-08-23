package com.jmunoz.sec06.thread;

// Vemos la primera manera de crear un hilo, que es extendiendo de la clase Thread y
// sobreescribiendo el méto-do run().
public class Lec01EjemploThread extends Thread {

    private String name;

    public Lec01EjemploThread(String name) {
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
        // Este va a ser el hilo principal.
        System.out.println("Inicio: " + Thread.currentThread().getName());

        Lec01EjemploThread threadExample1 = new Lec01EjemploThread("Proceso A");
        Lec01EjemploThread threadExample2 = new Lec01EjemploThread("Proceso B");

        // Recordar: Para ejecutar el hilo, tenemos que llamar al méto-do start()
        //      Esto a su vez acaba llamando al méto-do run()
        // Pero, si en vez de llamar al méto-do start(), aquí llamamos al méto-do run()
        // entonces se ejecutan de manera bloqueante (vamos, que no habríamos hecho nada)
        threadExample1.start();
        threadExample2.start();

        System.out.println("Fin del hilo principal");
    }
}
