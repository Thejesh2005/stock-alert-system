package com.example;

public class AlertService {

    public static boolean checkAlert(double price, double threshold) {
        return price < threshold;
    }
}