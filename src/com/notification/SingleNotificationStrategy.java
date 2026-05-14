package com.notification;

public class SingleNotificationStrategy implements NotificationStrategy {
	
	private String type;
	public SingleNotificationStrategy(String type) {
	    this.type = type;
	}
	
	@Override
	public void execute(NotificationFacade facade, String recipient, String message) {
	    System.out.println("Tek kanal stratejisi: " + type);
	    facade.sendSimple(type, recipient, message);
	}

}
