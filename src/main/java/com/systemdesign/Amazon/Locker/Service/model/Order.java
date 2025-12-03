package com.systemdesign.Amazon.Locker.Service.model;

import lombok.Getter;

import java.util.List;

@Getter
public class Order {
    private final String orderId;
    private final Customer customer;
    private final List<Item> items;
    private final LockerLocation deliveryLocation;
    private boolean isReturnRequested = false;
    public Order(String orderId, Customer customer, List<Item> items, LockerLocation location) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.deliveryLocation = location;
    }

    public String getOrderId() {
        return orderId;
    }

    public void markForReturn() {
        this.isReturnRequested = true;
    }

    public boolean isReturnRequested() {
        return isReturnRequested;
    }

    public LockerLocation getDeliveryLocation() {
        return this.deliveryLocation;
    }

    // getters...
}

