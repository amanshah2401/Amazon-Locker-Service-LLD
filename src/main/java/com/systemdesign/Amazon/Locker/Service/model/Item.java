package com.systemdesign.Amazon.Locker.Service.model;

import lombok.Getter;

@Getter
public class Item {
    private final String itemId;
    private final String name;
    private final int quantity;

    public Item(String itemId, String name, int quantity) {
        this.itemId = itemId;
        this.name = name;
        this.quantity = quantity;
    }

    // getters...
}
