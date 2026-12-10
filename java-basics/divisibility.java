import java.util.Scanner;
public class divisibility {
    public static void main(String[]args){
        Scanner num = new Scanner(System.in);
        System.out.print("Enter the number: ");
        double a = num.nextDouble();
        num.close();
        if((a%3==0) && (a%5!=0)){
            System.out.println("The number is only divisible by 3");
        }
        else if((a%3!=0) && (a%5==0)){
            System.out.println("The number is only dividible by 5");

        }
        else if((a%3==0) && (a%5==0)){
            System.out.println("The number is divisible both by 3 and 5");

        }
        else{
            System.out.println("the number is neither divisible by 5 not by 3");
        }
    }
}
