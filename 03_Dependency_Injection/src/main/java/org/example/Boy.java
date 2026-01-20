package org.example;

public class Boy {
    public static void main(String[] args) {

        //ways of injecting dependencies to dependable classes
        Girl girl = new Girl(); //dependency
        girl.chat();
    }
}