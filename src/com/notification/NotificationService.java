package com.notification;

public class NotificationService {

    private NotificationFacade facade = new NotificationFacade();

    public void send(String type, String recipient, String message) {
        facade.sendWithLogging(type, recipient, message);
    }

    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        
        System.out.println("=== Loglamalı Gönderim ===");
        service.send("email", "test@gmail.com", "Merhaba!");
        
        System.out.println();
        
        System.out.println("=== Basit Gönderim ===");
        NotificationFacade facade = new NotificationFacade();
        facade.sendSimple("sms", "+905551463723", "Merhaba!");
    }
}