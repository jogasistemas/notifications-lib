
package com.notifications.lib.domain;

public class Notification<T> {

    private final ChannelType channelType;
    private final String userId;
    private final T payload;

    public Notification(ChannelType channelType, String userId, T payload) {
        this.channelType = channelType;
        this.userId = userId;
        this.payload = payload;
    }

    public ChannelType getChannelType() {
        return channelType;
    }

    public String getUserId() {
        return userId;
    }

    public T getPayload() {
        return payload;
    }
}
