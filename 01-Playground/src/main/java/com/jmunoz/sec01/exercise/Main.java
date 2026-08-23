package com.jmunoz.sec01.exercise;

import javax.xml.crypto.Data;
import java.util.List;

public class Main {

    static void main() {
        var user1 = new User("JM", "José Manuel");
        var user2 = new User("JM", "José Marin");
        var user3 = new User("AG", "Adriana García");

        DataStore<User, String> userStore = new DataStore<>();

        try {
            System.out.println("Añadiendo usuarios...");

            userStore.add(user1.id(), user1);
            userStore.add(user2.id(), user2);
            userStore.add(user3.id(), user3);
//            userStore.add(null, user3);

            printList(userStore);

            System.out.println("Encontrado: " + userStore.find(user3.id()));
            System.out.println("Eliminado: " + userStore.remove(user1.id()));

        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

        printList(userStore);
    }

    static <T, K> void printList(DataStore<T, K> dataStore) {
        System.out.println();
        for (T value : dataStore.getAll()) {
            System.out.println(value);
        }
        System.out.println();
    }
}
