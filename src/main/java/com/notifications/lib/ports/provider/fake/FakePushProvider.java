
package com.notifications.lib.ports.provider.fake;

import com.notifications.lib.domain.payload.PushPayload;
import com.notifications.lib.ports.provider.PushProvider;

public class FakePushProvider implements PushProvider {

    @Override
    public boolean send(String userId, PushPayload payload) {
        System.out.println("Fake PUSH sent to " + userId + ": " + payload.getTitle());
        return true;
    }
}
