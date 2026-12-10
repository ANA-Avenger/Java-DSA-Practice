import java.util.Scanner;

public class one_missing_element {

    public static int missingNum(int arr[]) {
        long n = arr.length + 1;
        long sum = 0;
        long array_sum = n * (n + 1) / 2;
        for (int ele : arr) {
            sum += ele;
        }
        return (int) (array_sum - sum);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(missingNum(arr));
        sc.close();
    }
}