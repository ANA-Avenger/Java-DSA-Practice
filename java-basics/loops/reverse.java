import java.util.Scanner;
public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = sc.nextInt();
        sc.close();
        int r=0;

        while(a!=0){
            r*=10;
            r += a%10;
            a/=10;
        }
        System.out.println(r);
    }
}
