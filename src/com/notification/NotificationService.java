package com.notification;

public class NotificationService {

    private NotificationFacade facade = new NotificationFacade();

    public NotificationService() {
        facade.addObserver(new LogObserver());
        facade.addObserver(new StatisticsObserver());
    }

    public void sendWithStrategy(NotificationStrategy strategy, String recipient, String message) {
        strategy.execute(facade, recipient, message);
    }

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        System.out.println("=== Tek Kanal Stratejisi ===");
        service.sendWithStrategy(new SingleNotificationStrategy("email"), "test@gmail.com", "Merhaba!");

        System.out.println();

        System.out.println("=== Çoklu Kanal Stratejisi ===");
        service.sendWithStrategy(new MultiNotificationStrategy(), "+905551463723", "Merhaba!");
    }
}