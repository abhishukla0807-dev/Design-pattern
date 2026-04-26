package com.abhishek.designpatterns.creational.singleton;




public class Singleton {

    //1. private static instance of the class
    private static Singleton instance;// null by default


    //2. private constructor to prevent instantiation from outside the class
    private Singleton() {



    }
    //3. public static getInstance method to provide access to the instance
public Singleton getInstance() {


      if (instance==null ) {
          synchronized (Singleton.class) {
              if (instance==null ) {
                  instance = new Singleton();
              }
          }
        }


        return instance;
    }

    //4. indivisual  public methods and variables of the class
public void  someMethod() {
        System.out.println("Hello from Singleton!");
    }
}

