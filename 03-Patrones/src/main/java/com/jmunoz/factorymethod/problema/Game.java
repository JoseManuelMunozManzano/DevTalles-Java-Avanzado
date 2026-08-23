package com.jmunoz.factorymethod.problema;

public class Game {

    static void main() {
        // El problema es que queremos crear distintos tipos de enemigos, pero
        // los estamos instanciando directamente utilizando el operador new.
        // El problema es que el código del cliente, en este caso Game, conoce
        // demasiado sobre las clases concretas.
        // Si queremos cambiar la forma de creación, por ejemplo, agregar enemigos
        // con configuraciones diferentes, tenemos que modificar el código del cliente.
        // Esto rompe con uno de los principios SOLID, el de open/close.
        // La solución es crear fábricas especializadas.
        Enemy goblin = new Enemy("Goblin");
        Enemy troll = new Enemy("Troll");

        goblin.attack();    // Salida: Goblin ataca ferozmente.
        troll.attack();     // Salida: Goblin ataca ferozmente.
    }
}
