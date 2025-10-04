package org.example.strategy.implementation;

import org.example.strategy.utilities.DriveInterface;

public class SpecialDriveImpl implements DriveInterface {

    @Override
    public void drive()
    {
        System.out.println("Driving above 200 km/hr");
    }
}
