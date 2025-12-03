package com.systemdesign.Amazon.Locker.Service.model;

import com.systemdesign.Amazon.Locker.Service.enums.LockerSize;
import com.systemdesign.Amazon.Locker.Service.enums.LockerStatus;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class LockerLocation {
    private final String locationId;
    private final String address;
    private final String geoCoordinates;
    private final List<Locker> lockers;
    private final String operationalHours;
    public LockerLocation(String id, String address, String geo, String opHours) {
        this.locationId = id;
        this.address = address;
        this.geoCoordinates = geo;
        this.operationalHours = opHours;
        this.lockers = new ArrayList<>();
    }

    public String getLocationId() {
        return locationId;
    }

    public void addLocker(Locker locker) {
        lockers.add(locker);
    }

    public Locker findAvailableLocker(LockerSize size) {
        return lockers.stream()
                .filter(l -> l.getStatus() == LockerStatus.AVAILABLE && l.getSize().ordinal() >= size.ordinal())
                .findFirst()
                .orElse(null);
    }

    // getters...
}

