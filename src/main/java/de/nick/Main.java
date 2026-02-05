package de.nick;


import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        System.out.println("Hello, World!");
        Customer otto = new Customer("otto",0,0);
        otto.buyTicket(1);
        otto.editTicket(3,4,8,2,19,22);
        otto.playTicket();

    }
}