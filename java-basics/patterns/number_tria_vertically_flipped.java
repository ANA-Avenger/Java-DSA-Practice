import java.util.Scanner;

public class number_tria_vertically_flipped {
    public static void main(String[] args) {
        Scanner dc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = dc.nextInt();
        dc.close();
        for(int i=1; i<=n; i++){
            int a= 1;
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");

            }
            for(int j=1; j<=i; j++){
                System.out.print(a+" ");
                a++;

            }System.out.println();
        }
    }
}
