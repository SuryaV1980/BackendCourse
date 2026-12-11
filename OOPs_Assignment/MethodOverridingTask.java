package others2;

// Task 2: Method Overriding

class BaseEmployee {

    String name;
    double salary;

    BaseEmployee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    double calculateBonus() {
        return salary * 0.05;
    }
}

class DeveloperEmployee extends BaseEmployee {

    DeveloperEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    double calculateBonus() {
        return salary * 0.12;
    }
}

class ManagerEmployee extends BaseEmployee {

    ManagerEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    double calculateBonus() {
        return salary * 0.20;
    }
}

public class MethodOverridingTask {

    public static void main(String[] args) {

        // Task 2: Method Overriding

        BaseEmployee emp1 = new DeveloperEmployee("Surya", 60000);
        BaseEmployee emp2 = new ManagerEmployee("Anand", 90000);

        System.out.println("Developer Bonus: " + emp1.calculateBonus());
        System.out.println("Manager Bonus: " + emp2.calculateBonus());
    }
}
