import java.util.Scanner;
import java.util.Arrays;

public class EvenOdd_indexed_sum {
    public static void even_odd() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length of array: ");
        int n = sc.nextInt();
        System.out.println("Enter elements of array: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (i % 2 != 0) {
                arr[i] *= 2;

            } else if (i%2 == 0) {
                arr[i] += 10;
            }
        }
        sc.close();
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        even_odd();
    }
}
