package org.example.observerDesignPattern.observable;
import org.example.observerDesignPattern.observer.ObserverInterface;

public interface ObservableInterface {

    //Generalise Observable Interface
    public void add(ObserverInterface observer);

    public void remove(ObserverInterface observer);

    public void notifySubscriber();

    public void setData(int newData);
    public int getData();
    public String getProduct();

}

