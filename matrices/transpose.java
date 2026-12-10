import java.util.Scanner;

public class transpose {
    public static void main(String[] args) {

        int row = 4, col = 4;
        int[][] arr = new int[row][col];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println();
        for (int i = 0; i < row; i++) {
            int temp;
            for (int j = 0; j < col; j++) {
                if (i < j) {
                    temp = arr[i][j];
                    arr[i][j] = arr[j][i];
                    arr[j][i] = temp;
                    
                }

            }
        }
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
