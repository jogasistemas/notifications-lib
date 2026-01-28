package com.example.notifications.providers;

import com.example.notifications.domain.Notification;
import com.example.notifications.domain.NotificationResult;

public interface NotificationProvider {

    NotificationResult deliver(Notification notification);

    String name();
}
