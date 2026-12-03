package com.java.Assignment3;

import java.util.LinkedHashMap;

public class CustomerOrders {

    public static void main(String[] args) {
        // LinkedHashMap preserves insertion order and rejects duplicate order IDs
        LinkedHashMap<String, String> orders = new LinkedHashMap<>();

        orders.put("ORD-101", "Laptop");
        orders.put("ORD-102", "Wireless Mouse");
        orders.put("ORD-103", "Mechanical Keyboard");

        System.out.println("Orders in placement order: " + orders);

        // Re-inserting an existing order ID updates its value while keeping its original position
        orders.put("ORD-102", "Gaming Mouse");
        System.out.println("After updating ORD-102: " + orders);
    }
}
// Q2. Scenario: E-commerce application storing customer orders in the exact order placed,
// without allowing duplicate order IDs.
// Map implementation: LinkedHashMap (maintains insertion order; duplicate key replaces old value).
