package com.notification;

public class NotificationFacade {

	private NotificationFactory factory = new NotificationFactory();
	
	public void sendWithLogging(String type,String recipient,String message) {
		
		Notification baseN=factory.create(type);
		Notification logD=new LoggingDecorator(baseN);
		logD.send(recipient,message);
	}
	
	public void sendSimple(String type,String recipient,String message) {
		
		Notification notification =factory.create(type);
		notification.send(recipient, message);
	}
}
