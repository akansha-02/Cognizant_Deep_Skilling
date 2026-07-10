package com.cognizant.observer;

public class ObserverTest {

    public static void main(String[] args) {

        StockMarket stockMarket = new StockMarket();

        Observer mobileUser = new MobileApp("Akanksha");

        Observer webUser = new WebApp("Rahul");

        stockMarket.registerObserver(mobileUser);

        stockMarket.registerObserver(webUser);

        stockMarket.setStock("TCS", 4250.50);

        System.out.println("\nRemoving Mobile Observer...\n");

        stockMarket.deregisterObserver(mobileUser);

        stockMarket.setStock("Infosys", 1580.75);
    }
}