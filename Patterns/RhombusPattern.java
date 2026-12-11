package others2;

public class RhombusPattern {

    public static void main(String[] args) {

        int n = 5;

        // 8. Rhombus Pattern
        for (int i = 1; i <= n; i++) {
            for (int s = 1; s < i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
