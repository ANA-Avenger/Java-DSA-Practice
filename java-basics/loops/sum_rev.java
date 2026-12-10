import java.util.Scanner;
public class sum_rev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = sc.nextInt();
        sc.close();
        int add = 0;
        int rev = 0;
        while(a!=0){
            add += a%10;
            a/=10;
        }
        System.out.println("The sum of digits is "+ add);
        while(add!=0){
            rev*=10;
            rev+= add%10;
            add/=10;
        }
        System.out.println("The reverse of " + add + " is " +rev);
    }
}
