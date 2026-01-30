package com.notifications.lib.examples;

import com.notifications.lib.adapters.channel.PushChannelSender;
import com.notifications.lib.application.service.NotificationService;
import com.notifications.lib.domain.ChannelType;
import com.notifications.lib.domain.Notification;
import com.notifications.lib.domain.payload.PushPayload;
import com.notifications.lib.ports.provider.fake.FakePushProvider;

import java.util.Map;

public class Demo {

    public static void main(String[] args) {

        // Provider fake (infraestructura)
        var pushProvider = new FakePushProvider();

        // Adapter del canal
        var pushSender = new PushChannelSender(pushProvider);

        // Caso de uso / servicio de aplicación
        var service = new NotificationService(
                Map.of(ChannelType.PUSH, pushSender)
        );

        // Modelo de dominio
        var notification = new Notification<>(
                ChannelType.PUSH,
                "user-123",
                new PushPayload("token123", "Title", "Body")
        );

        // Ejecución
        var result = service.send(notification);

        System.out.println(result);
    }
}
