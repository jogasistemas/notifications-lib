package com.example.notifications.domain;

public class Notification {

    private final Channel channel;
    private final String recipient;
    private final String subject;
    private final String content;

    private Notification(Channel channel, String recipient, String subject, String content) {
        this.channel = channel;
        this.recipient = recipient;
        this.subject = subject;
        this.content = content;
    }

    public Channel channel() { return channel; }
    public String recipient() { return recipient; }
    public String subject() { return subject; }
    public String content() { return content; }

    public static Notification email(String to, String subject, String content) {
        return new Notification(Channel.EMAIL, to, subject, content);
    }

    public static Notification sms(String phone, String content) {
        return new Notification(Channel.SMS, phone, null, content);
    }

    public static Notification push(String token, String content) {
        return new Notification(Channel.PUSH, token, null, content);
    }
}
