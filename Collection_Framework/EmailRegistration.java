package com.java.Assignment3;

import java.util.HashSet;

public class EmailRegistration {

    public static void main(String[] args) {
        // HashSet enforces uniqueness (no duplicate emails) with O(1) average lookup
    	HashSet<String> emails = new HashSet<>();

        emails.add("Kimchaeyoung@gmail.com");
        emails.add("yuki@gmail.com");
        emails.add("hina@gmail.com");

        System.out.println(emails);
    }
}
// Q4. Scenario: Registration system that should not allow duplicate email addresses.
// Collection: HashSet (java.util.HashSet)
