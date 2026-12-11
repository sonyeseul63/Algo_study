import java.util.Scanner;

public class Solution {
    static int power(int n, int m) {
        if (m == 0) return 1;

        return n * power(n, m - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int t = 1; t <= 10; t++) {
            int tc = sc.nextInt();
            int n = sc.nextInt();
            int m = sc.nextInt();

            System.out.println("#" + tc + " " + power(n, m));
        }
    }
}