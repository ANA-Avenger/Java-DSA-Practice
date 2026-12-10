import java.util.Scanner;

public class min_of_max_elements_eachrow {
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
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < row; i++) {
            int max = Integer.MIN_VALUE;
            for (int j = 0; j < col; j++) {
                max = Math.max(max, arr[i][j]);
            }
            min = Math.min(max, min);
        }
        System.out.println(min);
    }
}
