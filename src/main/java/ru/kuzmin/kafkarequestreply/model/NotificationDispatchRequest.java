package ru.kuzmin.kafkarequestreply.model;

public record NotificationDispatchRequest(String emailId, String content) {
}
