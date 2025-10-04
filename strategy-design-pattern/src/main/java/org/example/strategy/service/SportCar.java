package org.example.strategy.service;

import org.example.strategy.implementation.SpecialDriveImpl;

import java.util.Vector;

public class SportCar extends Vehicle {
    public SportCar(){
        super(new SpecialDriveImpl());
    }
}
