package com.notification;

public interface NotificationStrategy {

	void execute(NotificationFacade facade, String recipient, String message);
}
