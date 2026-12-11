package others2;

class StudentRecord {

    String name;
    int age;

    StudentRecord(String name) {
        this.name = name;
    }

    StudentRecord(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class ConstructorOverloadingTask {

    public static void main(String[] args) {

        // Task 1: Constructor Overloading

        StudentRecord s1 = new StudentRecord("Surya");
        StudentRecord s2 = new StudentRecord("Karthik", 22);

        s1.display();
        s2.display();
    }
}
