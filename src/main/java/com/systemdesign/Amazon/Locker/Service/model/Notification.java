package com.systemdesign.Amazon.Locker.Service.model;

import com.systemdesign.Amazon.Locker.Service.enums.NotificationType;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class Notification {
    final Object recipient;     // Customer OR DeliveryPerson
    private final String notificationId;
    private final NotificationType type;
    private final String message;
    private final Order order;
    private final Locker locker;
    private final LocalDateTime timestamp;

    public Notification(NotificationType type, String message,
                        Order order, Locker locker, Object recipient) {
        this.notificationId = UUID.randomUUID().toString();
        this.type = type;
        this.message = message;
        this.order = order;
        this.locker = locker;
        this.recipient = recipient;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }
}

