package com.notification;

public class EmailNotification implements Notification {


	public void send(String recipient, String message) {
		System.out.println("email gönderiliyor");
		System.out.println("alıcı:"+recipient);
		System.out.println("mesaj:"+message);
		System.out.println("sunucuya bağlanılıyor");
		System.out.println("email gönderildi!");
		
	}

}
