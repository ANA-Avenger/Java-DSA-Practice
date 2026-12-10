import java.util.Scanner;
public class composite {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the number: ");
        // int n = sc.nextInt();
        // int x = 0;
        // for(int i= 2; i<=n-1; i++){
        //     if(n%i==0){
        //         x=1;
        //         break;
        //     }
        //     if(x==1) System.out.println("Composite number");
        //     else if(x==0){
        //         System.out.println("prime number");
        //         break;
        //     }
        // }sc.close();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        int x = 0;
        for(int i= 2; i<=Math.sqrt(n); i++){
            if(n%i==0){
                x=1;
                break;
            }
            if(x==1) System.out.println("Composite number");
            else if(x==0){
                System.out.println("prime number");
                break;
            }
        }sc.close();
    }
}
