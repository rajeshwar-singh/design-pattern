package org.example.observerDesignPattern.observer;

import org.example.observerDesignPattern.observable.ObservableInterface;

public class EmailAlertObserver implements  ObserverInterface{

    String emailId;
    ObservableInterface observable;
    String notificationType = "Email";

    //Constructor Injection
    public EmailAlertObserver(ObservableInterface observable, String emailId)
    {
        this.emailId = emailId;
        this.observable = observable;
    }

    String message = "Notification Type: "+ notificationType  + " alert, hurry up stocks back Mr. ";
    @Override
    public void update()
    {
        sendEmail(emailId, message);
    }

    public void sendEmail(String emailId, String message)
    {
        System.out.println(message + emailId);
    }

}
