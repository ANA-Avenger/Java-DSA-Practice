import java.util.Scanner;
public class diamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        sc.close();
        int nsp= n-1, nst= 1;
        for(int i =1; i<=n; i++){
            for(int j = 1; j<=nsp; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=nst; j++){
                System.out.print("* ");
            }System.out.println();
            nsp-=1;
            nst+=2;
    
        }nsp+=2;
        nst-=4;
        for(int i=1; i<=n;i++){
            for(int j=1; j<=nsp; j++ ){
                System.out.print("  ");
            }
            for(int j=1; j<=nst; j++){
                System.out.print("* ");
            }System.out.println();
            nsp+=1;
            nst-=2;
        }
    }
}
