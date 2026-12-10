import java.util.Scanner;

public class a_raiseto_b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter the power b: ");
        int b = sc.nextInt();
        sc.close();
        int result= 1;

        for(int i=1; i<=b; i++){
            result *= a;
        }
        System.out.println(result);

    }
}
