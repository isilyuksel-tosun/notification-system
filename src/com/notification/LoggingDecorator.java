package com.notification;

public class LoggingDecorator extends NotificationDecorator {
	
	public LoggingDecorator(Notification notification) {
	    super(notification);
	}
	@Override
	public void send(String recipient, String message) {
	    System.out.println("[LOG] Bildirim gönderimi başladı.");
	    w.send(recipient, message);
	    System.out.println("[LOG] Bildirim gönderimi tamamlandı.");
	}

}
