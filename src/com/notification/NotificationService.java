package com.notification;

public class NotificationService {

    public void send(String type, String recipient, String message) {
        if (type.equals("email")) {
            System.out.println("Email gönderiliyor...");
            System.out.println("Alıcı: " + recipient);
            System.out.println("Mesaj: " + message);
            System.out.println("Sunucuya bağlanılıyor...");
            System.out.println("Email gönderildi!");

        } else if (type.equals("sms")) {
            System.out.println("SMS gönderiliyor...");
            System.out.println("Telefon: " + recipient);
            System.out.println("Mesaj: " + message);
            System.out.println("GSM operatörüne bağlanılıyor...");
            System.out.println("SMS gönderildi!");

        } else if (type.equals("push")) {
            System.out.println("Push bildirimi gönderiliyor...");
            System.out.println("Cihaz ID: " + recipient);
            System.out.println("Mesaj: " + message);
            System.out.println("Firebase'e bağlanılıyor...");
            System.out.println("Push gönderildi!");

        } else {
            System.out.println("Bilinmeyen bildirim tipi: " + type);
        }
    }

    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.send("email", "test@gmail.com", "Merhaba!");
        service.send("sms", "+905551463723", "Merhaba!");
        service.send("push", "device-token-123", "Merhaba!");
    }
}