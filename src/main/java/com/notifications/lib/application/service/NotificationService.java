
package com.notifications.lib.application.service;

import com.notifications.lib.adapters.channel.PushChannelSender;
import com.notifications.lib.domain.ChannelType;
import com.notifications.lib.domain.Notification;

import java.util.Map;

public class NotificationService {

    private final Map<ChannelType, PushChannelSender> senders;

    public NotificationService(Map<ChannelType, PushChannelSender> senders) {
        this.senders = senders;
    }

    public boolean send(Notification<?> notification) {
        var sender = senders.get(notification.getChannelType());
        if (sender == null) {
            throw new IllegalArgumentException("No sender for channel " + notification.getChannelType());
        }
        return sender.send((Notification) notification);
    }
}
