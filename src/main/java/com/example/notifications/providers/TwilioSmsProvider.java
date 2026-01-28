package com.example.notifications.providers;

import com.example.notifications.domain.*;

public class TwilioSmsProvider implements NotificationProvider {

    @Override
    public NotificationResult deliver(Notification notification) {
        System.out.println("[Twilio] SMS -> " + notification.recipient());
        return NotificationResult.ok(name());
    }

    @Override
    public String name() {
        return "Twilio";
    }
}
