import java.util.Scanner;
public class area_vs_perimeter {
    public static void main(String[]args){
        Scanner len = new Scanner(System.in);
        System.out.print("Enter length: ");
        double l = len.nextDouble();
        Scanner bdt = new Scanner(System.in);
        System.out.print("Enter Breadth: ");
        double b = bdt.nextDouble();
        double area = l*b;
        double perimeter = 2*(l+b);
        if(area > perimeter){
            System.out.println("The area is more than perimeter");
        }
        else{
            System.out.println("area is less than perimeter");
        }
        len.close();
        bdt.close(); 
        }
}
