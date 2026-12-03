package com.java.Assignment3;

import java.util.HashMap;

public class EmployeeRecords {

    public static void main(String[] args) {
        // HashMap stores unique Employee IDs as keys and Employee Names as values
        HashMap<Integer, String> employees = new HashMap<>();

        employees.put(101, "Kim Chaeyoung");
        employees.put(102, "Yuki");
        employees.put(103, "Hina");

        System.out.println("Initial Employee Records: " + employees);

        // Inserting an existing key (102) replaces the old employee name and returns the previous value
        String previousName = employees.put(102, "Yuki Tanaka");
        System.out.println("Replaced Employee at ID 102 (old name): " + previousName);
        System.out.println("Updated Employee Records: " + employees);
    }
}
// Q1. Scenario: Company maintains employee records (unique Employee ID -> Employee Name).
// When a new employee is added with an existing ID, the old employee name is replaced.
// Map implementation: HashMap (no duplicate keys; re-inserting a key overwrites the old value).
