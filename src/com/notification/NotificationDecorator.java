package com.notification;

public abstract class NotificationDecorator implements Notification{
	
	protected Notification w;
	
	public NotificationDecorator(Notification notification) {
		this.w=notification;
	}
	
	 @Override
	    public void send(String recipient, String message) {
	        w.send(recipient, message);
	    }

}
