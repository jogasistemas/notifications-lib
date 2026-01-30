package com.notifications.lib;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NotificationServiceTest {

    @Test
    void shouldCreateNotificationService() {
        NotificationService service = new NotificationService();
        assertNotNull(service);
    }

    @Test
    void shouldReturnDefaultStatus() {
        NotificationService service = new NotificationService();
        String status = service.getStatus();
        assertEquals("READY", status);
    }
}
