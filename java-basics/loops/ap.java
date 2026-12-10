
import java.util.Scanner;
public class ap {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("how many times u want to print: ");
        int n = sc.nextInt();
        for(int i = 2; i <= (3*n-1)  ; i+=3){
            System.out.println(i);
        }
        sc.close();
        
    }
}
