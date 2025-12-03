package com.systemdesign.Amazon.Locker.Service.model;

import lombok.Getter;

import java.util.List;
import java.util.UUID;

@Getter
public class Customer {
    private final String customerId;
    private final String name;
    private final String phone;
    private final String email;

    public Customer(String customerId, String name, String phone, String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public Order placeOrder(List<Item> items, LockerLocation preferredLocation) {
        return new Order(UUID.randomUUID().toString(), this, items, preferredLocation);
    }

    public void requestReturn(Order order) {
        order.markForReturn();
    }

    public void receiveNotification(Notification notification) {
        System.out.println("Notification for customer: " + notification.getMessage());
    }

    // getters...
}

