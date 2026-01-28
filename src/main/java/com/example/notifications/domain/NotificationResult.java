package com.example.notifications.domain;

public record NotificationResult(boolean success, String provider, String message) {

    public static NotificationResult ok(String provider) {
        return new NotificationResult(true, provider, "Sent successfully");
    }

    public static NotificationResult fail(String provider, String error) {
        return new NotificationResult(false, provider, error);
    }
}
