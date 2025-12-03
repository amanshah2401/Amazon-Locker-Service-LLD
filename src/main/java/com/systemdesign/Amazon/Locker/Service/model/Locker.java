package com.systemdesign.Amazon.Locker.Service.model;

import com.systemdesign.Amazon.Locker.Service.enums.LockerSize;
import com.systemdesign.Amazon.Locker.Service.enums.LockerStatus;
import lombok.Getter;

@Getter
public class Locker {
    private final String lockerId;
    private final LockerSize size;
    private LockerStatus status;
    private final LockerLocation location;
    private LockerPackage storedPackage;

    public Locker(String lockerId, LockerSize size, LockerLocation location) {
        this.lockerId = lockerId;
        this.size = size;
        this.location = location;
        this.status = LockerStatus.AVAILABLE;
    }

    public boolean canFit(LockerPackage package_) {
        return this.size.ordinal() >= package_.size.ordinal();
    }

    public void assignPackage(LockerPackage lockerPackage) {
        if (status != LockerStatus.AVAILABLE) throw new IllegalStateException("Locker not available");
        if (!canFit(lockerPackage)) throw new IllegalArgumentException("Package too big");
        this.storedPackage = lockerPackage;
        this.status = LockerStatus.OCCUPIED;
    }

    public String getLockerId() {
        return lockerId;
    }

    public LockerSize getSize() {
        return size;
    }

    public LockerStatus getStatus() {
        return status;
    }

    public LockerLocation getLocation() {
        return location;
    }

    public LockerPackage getStoredPackage() {
        return storedPackage;
    }

    public void clearPackage() {
        this.storedPackage = null;
        this.status = LockerStatus.AVAILABLE;
    }

    // getters...
}

