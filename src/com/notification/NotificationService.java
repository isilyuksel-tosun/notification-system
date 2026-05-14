package com.notification;

public class NotificationService {

 private NotificationFactory factory=new NotificationFactory();
 
 public void send(String type,String recipient,String message) {
	 Notification notification=factory.create(type);
	 notification.send(recipient, message);
 }

    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.send("email", "test@gmail.com", "Merhaba!");
        service.send("sms", "+905551463723", "Merhaba!");
        service.send("push", "device-token-123", "Merhaba!");
    }
}