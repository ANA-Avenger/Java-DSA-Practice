import java.util.Scanner;
import java.util.Arrays;

public class rotate_array {
    public static void right_rotate(int[] arr, int d) {
        int n = arr.length;
        d %= n;
        swap(arr, 0, n - 1);
        swap(arr, 0, d - 1);
        swap(arr, d, n - 1);
        System.out.println(Arrays.toString(arr));
    }

    public static void left_rotate(int[] arr, int d) {
        int n = arr.length;
        d %= n;
        swap(arr, 0, d - 1);
        swap(arr, d, n - 1);
        swap(arr, 0, n - 1);
        System.out.println(Arrays.toString(arr));
    }

    public static void swap(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many times u want to rotate: ");
        int d = sc.nextInt();
        System.out.print("Length of arr: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("press 1 for left rotate\npress 2 for right rotate");
        int a = sc.nextInt();
        if (a == 1)
            left_rotate(arr, d);
        else if (a == 2)
            right_rotate(arr, d);
        else
            System.out.print("Enter correct number");
        sc.close();
    }
}
