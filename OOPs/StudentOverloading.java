package com.java.Assignment3;

class StudentProfile {
    String name;
    int age;

    // Constructor 1: Only name provided
    StudentProfile(String name) {
        this.name = name;
        this.age = 0;
    }

    // Constructor 2: Both name and age provided
    StudentProfile(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        if (age > 0) {
            System.out.println("Student Name: " + name + ", Age: " + age);
        } else {
            System.out.println("Student Name: " + name + ", Age: Not Provided");
        }
    }
}

public class StudentOverloading {

    public static void main(String[] args) {
        StudentProfile s1 = new StudentProfile("Kim Min-jun");
        StudentProfile s2 = new StudentProfile("Park Seo-yeon", 21);

        s1.display();
        s2.display();
    }
}
// Q1. Student management system using constructor overloading
// (name only vs name and age).
