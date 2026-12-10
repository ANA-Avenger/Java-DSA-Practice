import java.util.Scanner;
public class small_alphabet_rev_tria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int a =n;
        sc.close();
        for(int i=1; i<=n; i++){
            for(int j=1; j<=a; j++){
                System.out.print((char)(j+96)+" ");
            }
            a--;
            System.out.println();
        }
    }
}
