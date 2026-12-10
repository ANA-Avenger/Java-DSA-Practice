import java.util.Scanner;

public class increase_decrease {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        increaseAndDecrease(n);
        sc.close();
    }
    public static void increaseAndDecrease(int x){
        if(x==0) return;
        System.out.print(x+" ");
        increaseAndDecrease(x-1);
        System.out.print(x+" ");
    }
}
