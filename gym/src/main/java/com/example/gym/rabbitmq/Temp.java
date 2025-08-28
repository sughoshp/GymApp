package com.example.gym.rabbitmq;

public class Temp {

    public static void main(String[] args) {
        String s1 = "Hello";
        String snw = s1.concat(" World");
        String s2 = "Hello World";
        String s3 = "Hello" + " World";
        String s4 = "Hello" + s1.substring(5);
        System.out.println(snw);
        if (s3.equals(s2)) {
            System.out.println("s1 and s2 are the same object");
        } else {
            System.out.println("s1 and s2 are different objects");
        }
    }
}
