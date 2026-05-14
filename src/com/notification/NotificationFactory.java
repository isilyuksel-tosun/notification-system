package com.notification;

public class NotificationFactory {

	public Notification create(String type) {
		
		String tip=type.toLowerCase();
		if(tip.equals("email")) {
			return new EmailNotification();
		}
		else if(tip.equals("sms")) {
			return new SmsNotification();
		}
		else if(tip.equals("push")) {
			return new PushNotification();
		}
		else {
            throw new IllegalArgumentException("Bilinmeyen tip: " + type);
        }
		
	}
}
