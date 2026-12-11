package others2;

class Employee {

    static int count = 0;

    int id;
    String name;

    void register(int id, String name) {
        this.id = id;
        this.name = name;
        count++;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

public class EmployeeCounter {

    public static void main(String[] args) {

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.register(101, "Kim Taehyung");
        e2.register(102, "Park Jimin");
        e3.register(103, "Jeon Jungkook");

        e1.display();
        e2.display();
        e3.display();

        System.out.println("Total Employees Created: " + Employee.count);
    }
}
