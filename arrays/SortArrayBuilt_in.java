import java.util.Arrays;
import java.util.Scanner;

public class SortArrayBuilt_in {
    public static void sort_array() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("The array is: " + Arrays.toString(arr));
        sc.close();
        Arrays.sort(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

    }

    public static void main(String[] args) {
        sort_array();

    }
}
