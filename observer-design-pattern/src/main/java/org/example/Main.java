package org.example;

import org.example.observerDesignPattern.observable.IphoneStockObservable;
import org.example.observerDesignPattern.observable.ObservableInterface;
import org.example.observerDesignPattern.observer.EmailAlertObserver;
import org.example.observerDesignPattern.observer.MobileAlertObserver;
import org.example.observerDesignPattern.observer.ObserverInterface;

public class Main {
    public static void main(String[] args) {
        // Orchestration

        ObservableInterface iphoneStockObservable = new IphoneStockObservable();

        ObserverInterface observer1 = new EmailAlertObserver(
                iphoneStockObservable,"rajeshwar.singh@varpra.com");

        ObserverInterface observer2 = new EmailAlertObserver(
                iphoneStockObservable, "9793anjalraj@gmail.com");

        ObserverInterface observer3 = new MobileAlertObserver(
                "7890343453", iphoneStockObservable);

        ObserverInterface observer4 = new MobileAlertObserver(
                "8923894309", iphoneStockObservable);

        //adding observer to observable list
        iphoneStockObservable.add(observer1);
        iphoneStockObservable.add(observer2);
        iphoneStockObservable.add(observer3);
        iphoneStockObservable.add(observer4);

        iphoneStockObservable.setData(10);

    }
}