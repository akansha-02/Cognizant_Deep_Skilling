package com.cognizant.proxy;

public class ProxyTest {

    public static void main(String[] args) {

        Image image1 = new ProxyImage("Nature.jpg");

        System.out.println("First time displaying image:");
        image1.display();

        System.out.println();

        System.out.println("Second time displaying image:");
        image1.display();
    }
}