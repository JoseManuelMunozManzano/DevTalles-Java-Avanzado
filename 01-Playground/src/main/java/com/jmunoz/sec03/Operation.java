package com.jmunoz.sec03;

// Declaramos una interface con UN solo méto-do abstracto.
// La anotación no es obligatoria, pero indica claramente al compilador de Java el sentido
// de existir de esta interface, y evita que se creen más métodos abstractos.
@FunctionalInterface
public interface Operation {
    int operate(int a, int b);

    // Podemos tener métodos con implementación por default.
    default String show() {
        return "Soy una operación";
    }

    default String show2() {
        return "Soy una operación";
    }

    // Podemos tener métodos estáticos, ya que son de la clase.
    // Estos métodos estáticos están implementando el méto-do operate().
    static Operation subtract() {
        return (a, b) -> a - b;
    }
}