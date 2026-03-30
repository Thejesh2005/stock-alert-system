package com.example;

public class App {
    public static void main(String[] args) throws Exception {

        while (true) {
            double price = 450;
            double threshold = 500;

            if (AlertService.checkAlert(price, threshold)) {
                System.out.println("ALERT: Stock below threshold!");
            } else {
                System.out.println("Stock is stable");
            }

            Thread.sleep(5000); // wait 5 seconds
        }
    }
}