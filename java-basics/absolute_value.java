import java.util.Scanner;
public class absolute_value {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int a = num.nextInt();
        if(a>0){
            System.out.print("The abs value is: "+a);
        }
        else if(a<0){
            System.out.println("The abs value is: "+(-a));
        }
        num.close();
    }
}

