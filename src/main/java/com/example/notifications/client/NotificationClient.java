package com.example.notifications.client;

import com.example.notifications.channels.NotificationChannel;
import com.example.notifications.domain.*;

import java.util.*;

public class NotificationClient {

    private final Map<Channel, NotificationChannel> channels;

    public NotificationClient(List<NotificationChannel> channelList) {
        this.channels = new HashMap<>();
        for (NotificationChannel c : channelList) {
            channels.put(c.type(), c);
        }
    }

    public NotificationResult send(Notification notification) {

        NotificationChannel channel = channels.get(notification.channel());

        if (channel == null) {
            return NotificationResult.fail("SYSTEM", "Channel not registered");
        }

        return channel.send(notification);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private final List<NotificationChannel> channels = new ArrayList<>();

        public Builder registerChannel(NotificationChannel channel) {
            channels.add(channel);
            return this;
        }

        public NotificationClient build() {
            return new NotificationClient(channels);
        }
    }
}
