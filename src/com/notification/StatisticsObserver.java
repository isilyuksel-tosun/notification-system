package com.notification;

public class StatisticsObserver implements NotificationObserver {
	
	private int count=0;
	
	@Override
	public void update(String type,String recipient,String message) {
		count++;
		System.out.println(count+". bildirim--Tipi:"+type+"--Alıcı:"+recipient+"--Mesaj:"+message);
	}

}
