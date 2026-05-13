package com.notification;

public class SmsNotification implements Notification {
	
	public void send(String recipient, String message) {
		  System.out.println("sms gönderiliyor");
          System.out.println("telefon: " + recipient);
          System.out.println("mesaj: " + message);
          System.out.println("operatöre bağlanılıyor");
          System.out.println("sms gönderildi!");
          
	}

}
