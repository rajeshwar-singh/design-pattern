package org.example.observerDesignPattern.observer;

import org.example.observerDesignPattern.observable.ObservableInterface;

public class MobileAlertObserver implements ObserverInterface{

    String mobileNumber;
    ObservableInterface observable;

    public MobileAlertObserver(String mobileNumber, ObservableInterface observable)
    {
        this.mobileNumber = mobileNumber;
        this.observable = observable;
    }

    @Override
    public void update()
    {
        sendMobileAlert(mobileNumber, "Hurry up stocks are getting back for user ");
    }

    public void sendMobileAlert(String mobileNumber, String message)
    {
        System.out.println(message + mobileNumber);
    }
}
