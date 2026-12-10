import java.util.Scanner;

public class alphabet_tria_vertically_flipped {
    public static void main(String[] args) {
        Scanner fc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = fc.nextInt();
        fc.close();
        for(int i=1; i<=n; i++){
            for(int j =1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print((char)(i+64)+" ");
            }System.out.println();
        }
    }
}