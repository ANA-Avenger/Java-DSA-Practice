import java.util.Scanner;
public class sides_of_triangle {
    public static void main(String[]args){
        Scanner first = new Scanner(System.in);
        System.out.print("Enter first side: ");
        double a = first.nextDouble();
        Scanner second = new Scanner(System.in);
        System.out.print("Enter second side: ");
        double b = second.nextDouble();
        Scanner third = new Scanner(System.in);
        System.out.print("Enter third side: ");
        double c = third.nextDouble();
        first.close();
        second.close();
        third.close();
        if(((a+b)<c) || ((b+c)<a) || ((a+c)<b)){
            System.out.println("A triangle cannot be formed");
        }
        else{
            System.out.println("A triangle can be formed");
        }
    }
    
}
