package com.systemdesign.Amazon.Locker.Service.model;

import com.systemdesign.Amazon.Locker.Service.enums.LockerSize;
import lombok.Getter;

@Getter
public class Package {
    protected final String packageId;
    protected LockerSize size;
    protected Order order;
    protected boolean isReturn;

    public Package(String packageId, LockerSize size, Order order, boolean isReturn) {
        this.packageId = packageId;
        this.size = size;
        this.order = order;
        this.isReturn = isReturn;
    }

    // getters...
}

