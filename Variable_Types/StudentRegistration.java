package others2;

class Student {

    String name;
    int rollNo;

    void register(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name);
    }
}

public class StudentRegistration {

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.register("Kim Min-jun", 101);
        s2.register("Park Seo-jun", 102);
        s3.register("Lee Ji-hoon", 103);

        s1.display();
        s2.display();
        s3.display();
    }
}
