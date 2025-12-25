package ru.kuzmin.kafkarequestreply.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Component;
import ru.kuzmin.kafkarequestreply.model.NotificationDispatchRequest;
import ru.kuzmin.kafkarequestreply.model.NotificationDispatchResponse;

import java.util.UUID;

@Component
@Slf4j
class NotificationDispatchListener {

    @SendTo
    @KafkaListener(topics = "${kafka.sync.request-topic}")
    NotificationDispatchResponse listen(NotificationDispatchRequest notificationDispatchRequest) {
        // ... processing logic
        log.info("NotificationDispatchRequest: {}", notificationDispatchRequest);
        UUID notificationId = UUID.randomUUID();
        return new NotificationDispatchResponse(notificationId);
    }
}
