package others2;

// Task 4: Inheritance

class StaffMember {

    int id;
    String name;

    StaffMember(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void displayResponsibilities() {
        System.out.println("General Staff Duties");
    }
}

class SoftwareDeveloper extends StaffMember {

    SoftwareDeveloper(int id, String name) {
        super(id, name);
    }

    @Override
    void displayResponsibilities() {
        System.out.println("Developer: " + name);
        System.out.println("Writes code and fixes bugs");
    }
}

class TeamManager extends StaffMember {

    TeamManager(int id, String name) {
        super(id, name);
    }

    @Override
    void displayResponsibilities() {
        System.out.println("Manager: " + name);
        System.out.println("Manages the team and projects");
    }
}

public class InheritanceTask {

    public static void main(String[] args) {

        // Task 4: Inheritance and Method Overriding

        StaffMember dev = new SoftwareDeveloper(101, "Karthik");
        StaffMember mgr = new TeamManager(201, "Praveen");

        dev.displayResponsibilities();
        mgr.displayResponsibilities();
    }
}
