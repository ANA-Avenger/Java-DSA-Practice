import java.util.Scanner;
public class profit_loss {
    public static void main(String[] args) {
        Scanner cp = new Scanner(System.in);
        System.out.print("Enter the cost price: ");
        double a = cp.nextDouble();
        Scanner sp = new Scanner(System.in);
        System.out.print("Enter the selling price: ");
        double b = sp.nextDouble();
        if(a>b){
            System.out.println("You made a loss!");
        }
        else if(a==b){
            System.out.println("Neither profit nor loss");
        }
        else{
            System.out.println("You made a profit!");
        }
        cp.close();
        sp.close();
    }
}
