import java.util.Scanner;

public class sum_of_elements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int[][] arr = new int[3][4];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int i = 0;
        while (i < arr.length) {
            int j = 0;
            while (j < arr[0].length) {
                sum += arr[i][j];
                j++;
            }
            i++;
        }
        System.out.println(sum);
        sc.close();
    }
}
