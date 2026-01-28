package com.example.notifications.channels;

import com.example.notifications.domain.*;

public interface NotificationChannel {

    Channel type();

    NotificationResult send(Notification notification);
}
