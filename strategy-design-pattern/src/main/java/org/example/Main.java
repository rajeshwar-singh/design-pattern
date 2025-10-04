package org.example;

import org.example.strategy.service.GoodsCar;
import org.example.strategy.service.SportCar;
import org.example.strategy.service.Vehicle;

public class Main {
    public static void main(String[] args) {
        Vehicle v1 = new GoodsCar();
        v1.drive();

        Vehicle v2 = new SportCar();
        v2.drive();
    }
}