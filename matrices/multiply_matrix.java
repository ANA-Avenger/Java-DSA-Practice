import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class multiply_matrix {
    public static void main(String[] args) {
        int row = 4, col = 3;
        int[][] arr1 = new int[row][col];
        int[][] arr2 = new int[row][col];
        List<Integer> ans = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr1[i][j] = sc.nextInt();
            }

        }
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                arr2[i][j] = sc.nextInt();
            }

        }for(int i=0; i<arr1.length; i++){
            for(int j=0; j<arr2[0].length; j++){
                
            }
        }

    }
}
