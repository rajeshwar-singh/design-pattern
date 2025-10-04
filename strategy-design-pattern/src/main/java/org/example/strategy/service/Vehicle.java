package org.example.strategy.service;

import org.example.strategy.utilities.DriveInterface;

public class Vehicle {

    DriveInterface driveStrategy;

    //constructor injection
    Vehicle(DriveInterface driveStrategy)
    {
        this.driveStrategy = driveStrategy;
    }

    public void drive()
    {
        driveStrategy.drive();
    }
}
