import java.util.Scanner;

public class ternary {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the number: ");
        double a = sc.nextDouble();
        sc.close();
        System.out.print((a%2==0) ? "EVEN" : "ODD");
    }
}
