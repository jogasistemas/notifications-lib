
package com.notifications.lib.ports.provider;

import com.notifications.lib.domain.payload.PushPayload;

public interface PushProvider {
    boolean send(String userId, PushPayload payload);
}
