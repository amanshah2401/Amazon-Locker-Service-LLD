package com.systemdesign.Amazon.Locker.Service.model;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class LockerService {
    private final List<LockerLocation> locations;

    public LockerService() {
        this.locations = new ArrayList<>();
    }

    public void addLocation(LockerLocation location) {
        locations.add(location);
    }

    public LockerLocation findNearestLocation(String geoCoordinates) {
        return locations.get(0); // simplified for LLD
    }

    public Locker assignPackageToLocker(LockerPackage lockerPackage) {
        LockerLocation loc = lockerPackage.order.getDeliveryLocation();
        Locker locker = loc.findAvailableLocker(lockerPackage.size);
        if (locker != null) {
            locker.assignPackage(lockerPackage);
        }
        return locker;
    }

    public void sendNotification(Notification notification) {
        if (notification.recipient instanceof Customer c) c.receiveNotification(notification);
        if (notification.recipient instanceof DeliveryPerson dp) dp.receiveNotification(notification);
    }
}

