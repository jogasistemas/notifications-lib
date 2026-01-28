package com.example.notifications.providers;

import com.example.notifications.domain.*;

public class SendGridEmailProvider implements NotificationProvider {

    @Override
    public NotificationResult deliver(Notification notification) {
        System.out.println("[SendGrid] Email -> " + notification.recipient());
        return NotificationResult.ok(name());
    }

    @Override
    public String name() {
        return "SendGrid";
    }
}
