package com.jmunoz.sec01.exercise;

import java.util.*;

public class DataStore<T, K> {

    private final List<T> dataList = new ArrayList<>();
    private final Map<K, T> dataMap = new HashMap<>();

    public boolean add(K key, T item) {
        Objects.requireNonNull(key, "La clave no puede ser nula");
        Objects.requireNonNull(item, "El item no puede ser nulo");

        if (dataMap.containsKey(key)) {
            return false;
        }

        dataMap.put(key, item);
        dataList.add(item);
        return true;
    }

    public T remove(K key) {
        Objects.requireNonNull(key, "La clave no puede ser nula");

        T item = dataMap.remove(key);
        if(item != null) {
            dataList.remove(item);
        }

        return item;
    }

    public T find(K key) {
        Objects.requireNonNull(key, "La clave no puede ser nula");
        return dataMap.getOrDefault(key, null);
    }

    // Ojo! Devolvemos una copia INMUTABLE de nuestra dataList.
    public List<T> getAll() {
        return Collections.unmodifiableList(dataList);
    }
}
