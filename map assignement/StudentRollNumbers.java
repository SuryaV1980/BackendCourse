package com.java.Assignment3;

import java.util.TreeMap;

public class StudentRollNumbers {

    public static void main(String[] args) {
        // TreeMap automatically sorts keys (roll numbers) in ascending natural order
        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(105, "Choi Yoo-na");
        students.put(101, "Kim Min-jun");
        students.put(103, "Lee Ji-hoon");
        students.put(102, "Park Seo-yeon");

        System.out.println("Students sorted by Roll Number (ascending): " + students);

        // Inserting a duplicate roll number replaces the old student name
        students.put(103, "Lee Ji-eun");
        System.out.println("After updating Roll No 103: " + students);
    }
}
// Q3. Scenario: College storing student roll numbers and names, always displayed in ascending order.
// Map implementation: TreeMap (keys sorted by natural Comparable order or Comparator; no duplicate keys).
