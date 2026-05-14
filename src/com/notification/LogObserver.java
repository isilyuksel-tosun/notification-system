package com.notification;

public class LogObserver implements NotificationObserver {
	
	@Override
    public void update(String type, String recipient, String message) {
        System.out.println("[LOG] Gönderilen Tip: " + type + " | Alıcı: " + recipient + " | Mesaj: " + message);
    }

	
}
