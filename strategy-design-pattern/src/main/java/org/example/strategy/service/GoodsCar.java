package org.example.strategy.service;

import org.example.strategy.implementation.NormalDriveImpl;

public class GoodsCar extends Vehicle{
    public GoodsCar(){
        super(new NormalDriveImpl());
    }
}
