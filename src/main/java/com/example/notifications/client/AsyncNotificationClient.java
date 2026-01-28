package com.example.notifications.client;

import com.example.notifications.domain.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class AsyncNotificationClient {

    private final NotificationClient client;

    public AsyncNotificationClient(NotificationClient client) {
        this.client = client;
    }

    public CompletableFuture<NotificationResult> sendAsync(Notification notification) {

        return CompletableFuture.supplyAsync(() -> client.send(notification))
                .exceptionally(ex ->
                        NotificationResult.fail("ASYNC", ex.getMessage())
                );
    }

    public CompletableFuture<List<NotificationResult>> sendBatchAsync(
            List<Notification> notifications
    ) {

        List<CompletableFuture<NotificationResult>> futures =
                notifications.stream()
                        .map(this::sendAsync)
                        .toList();

        return CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]))
                .thenApply(v ->
                        futures.stream()
                                .map(CompletableFuture::join)
                                .toList()
                );
    }
}
