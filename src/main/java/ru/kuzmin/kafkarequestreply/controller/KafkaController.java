package ru.kuzmin.kafkarequestreply.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import ru.kuzmin.kafkarequestreply.model.NotificationDispatchRequest;
import ru.kuzmin.kafkarequestreply.model.NotificationDispatchResponse;
import ru.kuzmin.kafkarequestreply.service.KafkaRequestReplyService;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {

    private final KafkaRequestReplyService kafkaService;

    public KafkaController(KafkaRequestReplyService kafkaService) {
        this.kafkaService = kafkaService;
    }

    @PostMapping("/send-and-receive")
    public ResponseEntity<NotificationDispatchResponse> sendAndReceive(
            @RequestBody NotificationDispatchRequest request) throws ExecutionException, InterruptedException {

        NotificationDispatchResponse response = kafkaService.dispatch(request);
        return ResponseEntity.ok(response);
    }
}