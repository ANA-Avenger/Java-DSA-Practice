import java.util.Scanner;

public class vertical_tria {
    public static void main(String[] args) {
        Scanner cc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = cc.nextInt();
        cc.close();
        for(int i=1; i<=n; i++){
            for(int j =1; j<=i-1;j++){
                System.out.print("  ");
            }
            for(int j =1; j<=n-i+1; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
