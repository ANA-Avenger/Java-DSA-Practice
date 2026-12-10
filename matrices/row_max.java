import java.util.Scanner;

public class row_max {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int row = sc.nextInt();
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        
        int row_no = -1;
        int max_sum = Integer.MIN_VALUE;
        for (int i = 0; i < row; i++) {
            int sum = 0;
            for (int j = 0; j < col; j++) {
                sum += arr[i][j];
            }
            if (sum > max_sum) {
                max_sum = sum;
                row_no++;
            }

        }
        System.out.println(max_sum+" "+row_no);
    }
}