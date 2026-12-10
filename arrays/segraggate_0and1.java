import java.util.Scanner;

public class segraggate_0and1 {
    public static void segraggate(int[] arr) {
        int NumOfZeroes = 0;
        int NumOfOnes = 0;

        for (int ele : arr) {
            if (ele == 0) {
                NumOfZeroes++;
            } else if (ele == 1) {
                NumOfOnes++;
            }
        }
        for (int i = 0; i < NumOfZeroes; i++) {
            arr[i] = 0;
        }
        for (int i = NumOfZeroes; i < arr.length; i++) {
            arr[i] = 1;
        }
        for (int ele : arr)
            System.out.print(ele);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        n = arr.length;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        segraggate(arr);
    }
}
