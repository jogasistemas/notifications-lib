
package com.notifications.lib.adapters.channel;

import com.notifications.lib.domain.Notification;
import com.notifications.lib.domain.payload.PushPayload;
import com.notifications.lib.ports.provider.PushProvider;

public class PushChannelSender {

    private final PushProvider provider;

    public PushChannelSender(PushProvider provider) {
        this.provider = provider;
    }

    public boolean send(Notification<PushPayload> notification) {
        return provider.send(
                notification.getUserId(),
                notification.getPayload()
        );
    }
}
