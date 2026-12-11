package others2;

public class NumberIncreasingPyramid {

    public static void main(String[] args) {

        int n = 5;

        // 3. Number Increasing Pyramid
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
