package others2;

public class ReverseLeftHalfPyramid {

    public static void main(String[] args) {

        int n = 5;

        // 15. Reverse Left Half Pyramid
        for (int i = n; i >= 1; i--) {
            for (int s = 1; s <= n - i; s++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
