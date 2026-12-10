import java.util.Scanner;
public class sum_of_numbers {
    public static void main(String[]args){
        Scanner fn= new Scanner(System.in);
        System.out.print("Enter the 1st number: ");
        double a= fn.nextDouble();
        System.out.print("Enter the 2nd number: ");
        double b= fn.nextDouble();
        System.out.print("Enter the 3rd number: ");
        double c= fn.nextDouble();
        System.out.print("The sum is: ");
        System.out.print(a+b+c);
        fn.close();
    }
}
