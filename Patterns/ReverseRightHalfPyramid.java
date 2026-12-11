package others2;

public class ReverseRightHalfPyramid {

    public static void main(String[] args) {

        int n = 5;

        // 13. Reverse Right Half Pyramid
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
