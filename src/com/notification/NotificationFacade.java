package com.notification;

import java.util.ArrayList;
import java.util.List;

public class NotificationFacade {

    private NotificationFactory factory = new NotificationFactory();
    private List<NotificationObserver> observers = new ArrayList<>();

    public void addObserver(NotificationObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(String type, String recipient, String message) {
        for (NotificationObserver observer : observers) {
            observer.update(type, recipient, message);
        }
    }

    public void sendWithLogging(String type, String recipient, String message) {
        Notification baseN = factory.create(type);
        Notification logD = new LoggingDecorator(baseN);
        logD.send(recipient, message);
        notifyObservers(type, recipient, message);
    }

    public void sendSimple(String type, String recipient, String message) {
        Notification notification = factory.create(type);
        notification.send(recipient, message);
        notifyObservers(type, recipient, message);
    }
}