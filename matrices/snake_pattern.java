import java.util.Scanner;
public class snake_pattern {
    public static void main(String[] args) {
        int row= 4, col=3;
        int[][] arr = new int[row][col];
        Scanner sc = new Scanner(System.in);
        for(int i=0; i<row; i++){
            for(int j =0; j<col; j++){
                arr[i][j]= sc.nextInt();
            }
        }

        for(int i=0; i<row; i++){
            if(i%2==0){
                for(int j =0; j<col; j++){
                    System.out.print(arr[i][j]+" ");
                }
            }else{ 
                for(int j=col-1; j>=0; j--){
                    System.out.print(arr[i][j]+" ");
                }
            }System.out.println();
            
        }
    }
}
