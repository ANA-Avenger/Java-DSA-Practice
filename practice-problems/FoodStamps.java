import java.util.Scanner;

public class FoodStamps {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        long[] v = new long[n];
        long[] d = new long[n];

        for (int i = 0; i < n; i++) {
            v[i] = sc.nextLong();
        }

        for (int i = 0; i < n; i++) {
            d[i] = sc.nextLong();
        }

        long ans = 0;

        for (int meal = 1; meal <= m; meal++) {

            int maxIndex = 0;

            for (int i = 1; i < n; i++) {
                if (v[i] > v[maxIndex]) {
                    maxIndex = i;
                }
            }

            if (v[maxIndex] <= 0) {
                break;
            }

            ans += v[maxIndex];

            v[maxIndex] -= d[maxIndex];
        }

        System.out.println(ans);

        sc.close();
    }
}