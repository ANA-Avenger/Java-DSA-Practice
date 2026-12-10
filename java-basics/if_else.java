import java.util.Scanner;
public class if_else {
    public static void main(String[]args){
        Scanner even= new Scanner(System.in);
        System.out.print("Enter the integer: ");
        int a= even.nextInt();
        if (a%2==0) {
            System.out.println("The integer is positive");

        }
        else{
            System.out.println("The integer is odd");
        }
    even.close();
    }
}
