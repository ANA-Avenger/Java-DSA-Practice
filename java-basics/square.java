import java.util.Scanner;
public class square {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a= sc.nextInt();
        int s= a*a;
        System.out.print("The square of the number is: ");
        System.out.print(s);
        sc.close();

    }
}
