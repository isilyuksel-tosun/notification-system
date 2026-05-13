package com.notification;

public class PushNotification implements Notification{
	
	public void send(String recipient,String message) {
		System.out.println("push bildirimi gönderiliyor");
        System.out.println("cihaz ID: " + recipient);
        System.out.println("mesaj: " + message);
        System.out.println("firebase a bağlanılıyor");
        System.out.println("push gönderildi!");
		
	}

}
