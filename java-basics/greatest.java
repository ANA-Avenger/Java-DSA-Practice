import java.util.Scanner;
public class greatest {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter 2nd number: ");
        double b = sc.nextDouble();
        System.out.print("Enter 3rd number: ");
        double c = sc.nextDouble();
        if((a>b) && a>c){
            System.out.println("Greatest number is "+a);
        }
        else if(b>c && b>a){
            System.out.println("Greatest number is "+b);
        }
        else if(c>a && c>b){
            System.out.println("Greatest number is "+c);
        }
        else if(a==b && a>c){
            System.out.println("greatest number is "+a);
        }
        else if(a==b && a<c){
            System.out.println("greatest number is "+c);
        }
        else if(a==c && a>b){
            System.out.println("Greatest number is "+a);
        }
        else if(a==c && a<b){
            System.out.println("Greatest number is "+b);
        }
        else if(a==b && a==c){
            System.out.println("All are equal");
        }
        sc.close();
    }
    
}
