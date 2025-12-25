# KafkaRequestReply

Проект KafkaRequestReply демонстрирует реализацию паттерна "запрос-ответ" (Request-Reply) с использованием Apache Kafka в Spring Boot приложении. Проект позволяет отправлять запросы через Kafka и получать на них ответы синхронно.

## Стек технологий

- Spring Boot 3.5.5
- Java 21
- Spring Kafka
- Apache Kafka
- Docker и Docker Compose
- Lombok
- Maven

## Архитектура проекта

Проект реализует паттерн Request-Reply с использованием двух топиков:
- **Запросы**: `notification.dispatch.request` - для отправки запросов
- **Ответы**: `notification.dispatch.reply` - для получения ответов

Основные компоненты:

- `KafkaController` - REST-контроллер, принимающий HTTP-запросы и инициирующий обмен через Kafka
- `KafkaRequestReplyService` - сервис, реализующий логику отправки сообщений и ожидания ответа
- `NotificationDispatchListener` - слушатель, обрабатывающий входящие запросы и отправляющий ответы
- `KafkaConfig` - конфигурация Kafka, включающая настройку шаблонов для обмена сообщениями

## Запуск проекта

1. Запустите инфраструктуру Kafka с помощью Docker Compose:
```bash
  docker-compose up -d
```

2. Запустите Spring Boot приложение:
```bash
  ./mvnw spring-boot:run
```

3. Kafka UI будет доступен по адресу: `http://localhost:8080`

## Использование

### Отправка запроса через REST API

Отправьте POST-запрос на `/api/kafka/send-and-receive`:

```http request
POST http://localhost:8080/api/kafka/send-and-receive
Content-Type: application/json

{
  "emailId": "user@email.com",
  "content": "Notificate user about changes"
}
```

Пример curl-команды:
```bash
    curl -X POST http://localhost:8080/api/kafka/send-and-receive \
      -H "Content-Type: application/json" \
      -d '{"emailId": "user@email.com", "content": "Notificate user about changes"}'
```

### Примеры запросов

Файл `requests.http` содержит готовые примеры запросов для использования в IDE (IntelliJ IDEA, VS Code):

```http
POST http://localhost:8080/api/kafka/send-and-receive
Content-Type: application/json

{
  "emailId": "user@email.com",
  "content": "Notificate user about changes"
}
```

## Конфигурация

Конфигурация Kafka и топиков находится в классе `SynchronousKafkaProperties`, где определены имена топиков для запросов и ответов.

## Особенности реализации

- Используется `ReplyingKafkaTemplate` для синхронного обмена сообщениями
- При отправке запроса автоматически генерируется correlation ID для сопоставления запроса и ответа
- Реализация обеспечивает надежную доставку сообщений через Kafka
- Проект может быть легко расширен для обработки различных типов сообщений

## Дальнейшее развитие

- Добавление мониторинга и логирования
- Реализация таймаутов и повторных попыток
- Добавление аутентификации и авторизации для REST API
- Интеграция с базой данных для хранения состояния