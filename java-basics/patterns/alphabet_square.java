import java.util.Scanner;
public class alphabet_square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        sc.close();
        if(n>26) System.out.println("error");
        else{    
            for(int i=65; i<=64+n;i++){
                for(int j=1; j<=n; j++){
                    System.out.print((char)i+ " ");

                }System.out.println();
            }   
        }
    }
}
