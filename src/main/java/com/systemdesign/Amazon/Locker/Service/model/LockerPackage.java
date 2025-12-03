package com.systemdesign.Amazon.Locker.Service.model;

import com.systemdesign.Amazon.Locker.Service.enums.LockerSize;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Random;

@Getter
public class LockerPackage extends Package {
    private final String lockerId;
    private final String accessCode;
    private final LocalDateTime deliveredTime;
    private final int codeValidDays;
    private final DeliveryPerson deliveryPerson;

    public LockerPackage(String packageId, LockerSize size, Order order, boolean isReturn,
                         String lockerId, DeliveryPerson dp) {
        super(packageId, size, order, isReturn);
        this.lockerId = lockerId;
        this.deliveryPerson = dp;
        this.accessCode = generateAccessCode();
        this.deliveredTime = LocalDateTime.now();
        this.codeValidDays = 3; // default
    }

    private String generateAccessCode() {
        return String.valueOf(new Random().nextInt(900000) + 100000);
    }

    public boolean isAccessCodeValid() {
        return deliveredTime.plusDays(codeValidDays).isAfter(LocalDateTime.now());
    }

    public String getAccessCode() {
        return accessCode;
    }
}

