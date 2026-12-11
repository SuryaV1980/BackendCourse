package com.java.Assignment3;

class CompanyEmployee {
    int empId;
    String name;

    CompanyEmployee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    void displayDetails() {
        System.out.println("ID: " + empId + " | Name: " + name);
    }

    void displayResponsibility() {
        System.out.println("Responsibility: General company duties.");
    }
}

class Developer extends CompanyEmployee {
    String primaryLanguage;

    Developer(int empId, String name, String primaryLanguage) {
        super(empId, name);
        this.primaryLanguage = primaryLanguage;
    }

    @Override
    void displayResponsibility() {
        displayDetails();
        System.out.println("Role: Developer (" + primaryLanguage + ")");
        System.out.println("Responsibility: Designs, writes, tests, and maintains application code.");
    }
}

class Manager extends CompanyEmployee {
    int teamSize;

    Manager(int empId, String name, int teamSize) {
        super(empId, name);
        this.teamSize = teamSize;
    }

    @Override
    void displayResponsibility() {
        displayDetails();
        System.out.println("Role: Manager (Team Size: " + teamSize + ")");
        System.out.println("Responsibility: Plans project deliverables, mentors engineers, and coordinates releases.");
    }
}

public class EmployeeResponsibility {

    public static void main(String[] args) {
        CompanyEmployee dev = new Developer(201, "Kang Tae-oh", "Java");
        CompanyEmployee mgr = new Manager(202, "Park Min-young", 8);

        dev.displayResponsibility();
        System.out.println();
        mgr.displayResponsibility();
    }
}
// Q4. Inheritance and method overriding displaying responsibilities of Developer and Manager.
