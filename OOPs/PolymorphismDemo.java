package com.java.Assignment3;

class Calculator {
    // Method Overloading: same method name 'add', different parameter types
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}

class StaffMember {
    String name;
    double salary;

    StaffMember(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    double calculateBonus() {
        return salary * 0.05;
    }
}

class SeniorDeveloper extends StaffMember {
    SeniorDeveloper(String name, double salary) {
        super(name, salary);
    }

    // Method Overriding: specialized bonus calculation
    @Override
    double calculateBonus() {
        return salary * 0.15;
    }
}

class TeamLead extends StaffMember {
    TeamLead(String name, double salary) {
        super(name, salary);
    }

    // Method Overriding: specialized bonus calculation
    @Override
    double calculateBonus() {
        return salary * 0.20;
    }
}

public class PolymorphismDemo {

    public static void main(String[] args) {
        // Method Overloading demonstration
        Calculator calc = new Calculator();
        System.out.println("Integer Addition (10 + 25): " + calc.add(10, 25));
        System.out.println("Decimal Addition (12.5 + 7.75): " + calc.add(12.5, 7.75));

        // Method Overriding demonstration
        StaffMember dev = new SeniorDeveloper("Lee Ji-hoon", 80000);
        StaffMember lead = new TeamLead("Choi Yoo-na", 100000);

        System.out.println(dev.name + " Bonus: " + dev.calculateBonus());
        System.out.println(lead.name + " Bonus: " + lead.calculateBonus());
    }
}
// Q2. Calculator addition (method overloading) and employee bonus calculation (method overriding).
