package com.example.notifications.channels;

import com.example.notifications.domain.*;
import com.example.notifications.providers.NotificationProvider;

public class EmailChannel implements NotificationChannel {

    private final NotificationProvider provider;

    public EmailChannel(NotificationProvider provider) {
        this.provider = provider;
    }

    @Override
    public Channel type() {
        return Channel.EMAIL;
    }

    @Override
    public NotificationResult send(Notification notification) {
        return provider.deliver(notification);
    }
}
