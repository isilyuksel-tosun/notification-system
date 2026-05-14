package com.notification;

public class MultiNotificationStrategy implements NotificationStrategy{
	
	@Override
	public void execute(NotificationFacade facade, String recipient, String message) {
	    System.out.println("Çoklu kanal stratejisi başladı:");
	    facade.sendSimple("email", recipient, message);
	    facade.sendSimple("sms", recipient, message);
	    facade.sendSimple("push", recipient, message);
	}

}
