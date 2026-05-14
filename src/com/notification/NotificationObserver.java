package com.notification;

public interface NotificationObserver {

	void update(String type, String recipient, String message);
}
