import java.util.Scanner;

public class floor_sqrt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        sc.close();
        int root = 0;
        
        int high = x;
        int low = 1;
        while(low<=high){
            int mid = (low + high) / 2;
            if (mid*mid > x) {
                high = mid - 1;
                
            } else if (mid*mid < x) {
                root = mid;
                low = mid + 1;
            }else root =mid;
        }System.out.println(root);
    }
}
