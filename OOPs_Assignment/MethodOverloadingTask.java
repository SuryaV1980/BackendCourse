package others2;

// Task 2: Method Overloading

class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }
}

public class MethodOverloadingTask {

    public static void main(String[] args) {

        // Task 2: Method Overloading

        Calculator calc = new Calculator();

        System.out.println("Integer Addition: " + calc.add(10, 20));
        System.out.println("Double Addition: " + calc.add(5.5, 4.5));
    }
}
