import java.util.Scanner;
public class real_number_check {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        System.out.print("Enter the number: ");
        double a = num.nextDouble();
        int x = (int)a;
        if((a-x)>0){
            System.out.println("it is a decimal number");
        }
        else{
            System.out.println("it is an integer value");
        }
        num.close();
    }
}
