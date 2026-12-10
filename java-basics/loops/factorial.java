import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int a = sc.nextInt();
        sc.close();
        int fact = 1;
        for(int i = 1; i<=a; i++){
            fact*= i;
            System.out.println(fact);
        }
        //System.out.println(fact);
        
    }
}
