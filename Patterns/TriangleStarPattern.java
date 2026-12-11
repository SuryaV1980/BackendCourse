package others2;

public class TriangleStarPattern {

    public static void main(String[] args) {

        int n = 5;

        // 17. Triangle Star Pattern
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
