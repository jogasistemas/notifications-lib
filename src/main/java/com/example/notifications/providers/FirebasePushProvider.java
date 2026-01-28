package com.example.notifications.providers;

import com.example.notifications.domain.*;

public class FirebasePushProvider implements NotificationProvider {

    @Override
    public NotificationResult deliver(Notification notification) {
        System.out.println("[Firebase] Push -> " + notification.recipient());
        return NotificationResult.ok(name());
    }

    @Override
    public String name() {
        return "Firebase";
    }
}
