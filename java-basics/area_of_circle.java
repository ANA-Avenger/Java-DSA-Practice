import java.util.Scanner;
public class area_of_circle {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter radius: ");
        double r= sc.nextDouble();
        double a= 3.14*r*r;
        System.out.print("The area is: ");
        System.out.print(a);
        sc.close();
    }
    
}
