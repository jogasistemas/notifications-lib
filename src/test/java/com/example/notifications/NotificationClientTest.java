package com.example.notifications;

import com.example.notifications.channels.EmailChannel;
import com.example.notifications.client.NotificationClient;
import com.example.notifications.domain.*;
import com.example.notifications.providers.NotificationProvider;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class NotificationClientTest {

    @Test
    void shouldSendEmailSuccessfully() {

        NotificationProvider provider = mock(NotificationProvider.class);

        when(provider.deliver(any()))
                .thenReturn(NotificationResult.ok("MockProvider"));

        EmailChannel channel = new EmailChannel(provider);

        NotificationClient client =
                NotificationClient.builder()
                        .registerChannel(channel)
                        .build();

        NotificationResult result =
                client.send(Notification.email("user@mail.com", "Hi", "Hello"));

        assertTrue(result.success());
    }
}
