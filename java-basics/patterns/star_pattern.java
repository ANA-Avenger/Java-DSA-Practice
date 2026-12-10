import java.util.Scanner;
public class star_pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of coloumns: ");
        int col = sc.nextInt();
        sc.close();
        for(int i= 1; i<=rows; i++){
            for(int j = 1; j<=col; j++){
                System.out.print("*");
            }System.out.println();
        }
    }
}
