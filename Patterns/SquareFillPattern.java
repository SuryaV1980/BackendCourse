package others2;

public class SquareFillPattern {

    public static void main(String[] args) {

        int n = 5;

        // 11. Square Fill Pattern
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
