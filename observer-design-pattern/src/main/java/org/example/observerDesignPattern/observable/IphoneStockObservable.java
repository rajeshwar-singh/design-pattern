package org.example.observerDesignPattern.observable;

import org.example.observerDesignPattern.observer.ObserverInterface;

import java.util.ArrayList;
import java.util.List;


//concrete class for Observable Interface
public class IphoneStockObservable implements ObservableInterface{

    List<ObserverInterface> observers = new ArrayList<>();
    int data = 0;
    String product;
    @Override
    public void add(ObserverInterface observer)
    {
        observers.add(observer);
    }

    @Override
    public void remove(ObserverInterface observer){
        observers.remove(observer);
    }

    @Override
    public void notifySubscriber()
    {
        for(ObserverInterface observer : observers)
        {
            observer.update();
        }
    }
    @Override
    public void setData(int updatedData){
        if(data == 0)
        {
            notifySubscriber();
        }
        data += updatedData;
    }

    @Override
    public int getData()
    {
        return data;
    }
    @Override
    public String getProduct()
    {
        return product;
    }
}
