package com.java.Assignment3;

import java.util.ArrayList;

public class StudentMarks {

    public static void main(String[] args) {
        // ArrayList allows duplicates, maintains insertion order, and supports O(1) index-based retrieval
        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(85);
        marks.add(92);
        marks.add(85); // Duplicate mark allowed
        marks.add(78);
        marks.add(90);

        System.out.println("All Student Marks: " + marks);
        System.out.println("Total Students: " + marks.size());
        System.out.println("Mark at index 0: " + marks.get(0));
        System.out.println("Mark at index 2 (duplicate): " + marks.get(2));

        // Update mark at index 3
        marks.set(3, 82);
        System.out.println("Updated Marks List: " + marks);
    }
}
// Q1. Scenario: Student management application storing student marks, allowing duplicates,
// and retrieving marks using an index.
// Collection: ArrayList (java.util.ArrayList)
