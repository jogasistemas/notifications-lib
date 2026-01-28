package com.example.notifications.channels;

import com.example.notifications.domain.*;
import com.example.notifications.providers.NotificationProvider;

public class SmsChannel implements NotificationChannel {

    private final NotificationProvider provider;

    public SmsChannel(NotificationProvider provider) {
        this.provider = provider;
    }

    @Override
    public Channel type() {
        return Channel.SMS;
    }

    @Override
    public NotificationResult send(Notification notification) {
        return provider.deliver(notification);
    }
}
