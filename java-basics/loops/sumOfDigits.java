import java.util.Scanner;
public class sumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = sc.nextInt();
        if(a < 0){
            a = -a;
        }
        sc.close();
        int add = 0;
        while(a!=0){
            add+= a%10; // (add = add + a%10)
            a/= 10;
        }
        System.out.println(add);
        
    }
}
