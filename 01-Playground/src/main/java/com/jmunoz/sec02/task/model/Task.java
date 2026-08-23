package com.jmunoz.sec02.task.model;

import java.util.Objects;

public record Task(String id,
                   String title,
                   String description,
                   Boolean completed) {

    // Siempre que sobreescribamos equals debemos sobreescribir hashCode.
    // Esto es porque se establece un contrato entre ellos.
    // Si dos objetos son iguales según equals(), deben tener el mismo hashCode()
    // Si dos objetos tienen el mismo hashCode() no necesariamente tienen por qué ser iguales según equals()
    // En este caso el dato único es el id.
    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Task task = (Task) object;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
