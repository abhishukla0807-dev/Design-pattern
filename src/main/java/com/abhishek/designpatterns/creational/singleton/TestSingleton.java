package com.abhishek.designpatterns.creational.singleton;

public class TestSingleton{
    public static void main (String[] args) {


        // Get the singleton instance
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();

        // Check if both instances are the same
        System.out.println("Are both instances the same? " + (singleton1 == singleton2));


        // Call a method on the singleton instance
        singleton1.someMethod();
        singleton2.someMethod();


    }

    }



