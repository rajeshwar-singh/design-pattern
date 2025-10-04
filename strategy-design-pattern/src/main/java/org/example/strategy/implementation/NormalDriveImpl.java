package org.example.strategy.implementation;

import org.example.strategy.utilities.DriveInterface;

public class NormalDriveImpl implements DriveInterface {

    @Override
    public void drive()
    {
        System.out.println("Driving under 80 km/hr");
    }
}
