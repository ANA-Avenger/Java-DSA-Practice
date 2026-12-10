import java.util.Arrays;
import java.util.Scanner;

public class MissingNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter array elements: ");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        System.out.println("Sorted Array: " + Arrays.toString(arr));

        System.out.println("Missing numbers:");

        for (int i = 0; i < n - 1; i++) {

            int num = arr[i] + 1;

            while (num < arr[i + 1]) {
                System.out.println(num);
                num++;
            }
        }

        sc.close();
    }
}