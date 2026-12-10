import java.util.Scanner;

public class sequence {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        
        for (int i = 1; i <= (n + 1) / 2; i++) {
            System.out.println(i);
            if (i != n - i + 1) {
                System.out.println(n - i + 1);
            }
        }

        
        for (int i = (n + 1) / 2; i >= 1; i--) {
            System.out.println(i);
            if (i != n - i + 1) {
                System.out.println(n - i + 1);
            }
        }

        sc.close();
    }
}