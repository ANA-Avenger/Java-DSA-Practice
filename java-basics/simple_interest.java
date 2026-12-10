import java.util.Scanner;
public class simple_interest {
    public static void main(String[]args){
        Scanner si= new Scanner(System.in);
        System.out.print("Enter rate: ");
        double r = si.nextDouble();
        System.out.print("Enter principle: ");
        double p= si.nextDouble();
        System.out.print("Enter time: ");
        double t= si.nextDouble();
        double s= (p*r*t)/100;
        System.out.printf("Simple interest of principle %f and rate %f is: %f ", p, r, s); 
        si.close();
    }
}
