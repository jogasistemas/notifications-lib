package com.example.notifications.examples;

import com.example.notifications.client.*;
import com.example.notifications.channels.*;
import com.example.notifications.domain.*;
import com.example.notifications.providers.*;

import java.util.List;

public class NotificationExamples {

    public static void main(String[] args) {

        NotificationClient client =
                NotificationClient.builder()
                        .registerChannel(new EmailChannel(new SendGridEmailProvider()))
                        .registerChannel(new SmsChannel(new TwilioSmsProvider()))
                        .registerChannel(new PushChannel(new FirebasePushProvider()))
                        .build();

        AsyncNotificationClient async = new AsyncNotificationClient(client);

        async.sendBatchAsync(List.of(
                Notification.email("user@mail.com", "Welcome", "Hello!"),
                Notification.sms("+51999988877", "Your code is 1234"),
                Notification.push("token-xyz", "New alert!")
        )).thenAccept(results -> {
            System.out.println("=== Results ===");
            results.forEach(System.out::println);
        });
    }
}
