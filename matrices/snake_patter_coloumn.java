import java.util.Scanner;

public class snake_patter_coloumn {
    public static void main(String[] args) {
        int row = 4, col = 3;
        int[][] arr = new int[row][col];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }

        }System.out.println();
        for (int j = 0; j < col; j++) {
            if (j % 2 == 0) {
                for (int i = 0; i < row; i++) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();

            } else {
                for (int i = row - 1; i >= 0; i--) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
