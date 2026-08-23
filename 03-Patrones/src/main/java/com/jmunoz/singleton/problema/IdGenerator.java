package com.jmunoz.singleton.problema;

public class IdGenerator {

    private int currentId = 0;

    public int generateId() {
        return ++currentId;
    }
}
