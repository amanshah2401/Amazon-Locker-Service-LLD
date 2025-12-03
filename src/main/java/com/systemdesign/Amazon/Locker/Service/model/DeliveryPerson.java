package com.systemdesign.Amazon.Locker.Service.model;

import lombok.Getter;

@Getter
public class DeliveryPerson {
    private final String deliveryPersonId;

    public DeliveryPerson(String id) {
        this.deliveryPersonId = id;
    }

    public void deliverPackage(LockerPackage lockerPackage, Locker locker) {
        locker.assignPackage(lockerPackage);
    }

    public void pickUpReturn(LockerPackage lockerPackage, Locker locker) {
        locker.clearPackage();
    }

    public void receiveNotification(Notification notification) {
        System.out.println("Delivery Person Notification: " + notification.getMessage());
    }

    // getter
}

