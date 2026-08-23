package com.jmunoz.sec01;


import com.jmunoz.sec01.linkedList.LinkedList;

public class Lec06LinkedListSimple {

    static void main() {
        LinkedList<String> myLinkedList = new LinkedList<>();
        myLinkedList.add("Juan");
        myLinkedList.add("Pedro");
        myLinkedList.add("Faber");
        myLinkedList.add("José");
        myLinkedList.add("Adriana");
        myLinkedList.add("Tania");
        myLinkedList.printList();

        System.out.println("\nCambiamos Pedro por Marina");

        myLinkedList.update("Pedro", "Marina");
        myLinkedList.printList();

        System.out.println("\nEliminamos Juan");

        myLinkedList.delete("Juan");
        myLinkedList.printList();

        System.out.println("\nEliminamos Tania");

        myLinkedList.delete("Tania");
        myLinkedList.printList();

        System.out.println("\nEliminamos Faber");

        myLinkedList.delete("Faber");
        myLinkedList.printList();
    }
}
