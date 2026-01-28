package com.example.notifications.channels;

import com.example.notifications.domain.*;
import com.example.notifications.providers.NotificationProvider;

public class PushChannel implements NotificationChannel {

    private final NotificationProvider provider;

    public PushChannel(NotificationProvider provider) {
        this.provider = provider;
    }

    @Override
    public Channel type() {
        return Channel.PUSH;
    }

    @Override
    public NotificationResult send(Notification notification) {
        return provider.deliver(notification);
    }
}
