import java.util.Scanner;
public class print_upto_n{
    static int n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        print(1);
        sc.close();
    }
    public static void print(int x){
        if(x>n) return;
        System.out.print(x+" ");
        print(x+1);
    }
    // public static void print(int x, int n){
    //     if(x>n) return;
    //     System.out.print(x+" ");
    //     print(x+1,n);
    // }
    
}   