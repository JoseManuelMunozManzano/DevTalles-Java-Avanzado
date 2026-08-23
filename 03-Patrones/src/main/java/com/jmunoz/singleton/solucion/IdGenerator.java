package com.jmunoz.singleton.solucion;

public class IdGenerator {

    private static IdGenerator instance;
    private int currentId;

    private IdGenerator() {}

    public static IdGenerator getInstance() {
        if (instance == null) {
            instance = new IdGenerator();
        }
        return instance;
    }

    public int generateId() {
        return ++currentId;
    }
}
