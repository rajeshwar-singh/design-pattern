package org.example.strategy.service;

import org.example.strategy.implementation.NormalDriveImpl;

public class PassengerCar extends Vehicle{
    PassengerCar()
    {
        super(new NormalDriveImpl());
    }
}
