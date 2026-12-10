import java.util.Scanner;
public class triangle_vertically_flipped {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        sc.close();
        for(int i=1; i<=n;i++){
            for(int j = 1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

// for(int i=1; i<=n; i++){
//     for(int j =1; j<=n; j++){
//         if((i+j)>n){
//             System.out.print(" "+j+" ");
//         }
//         else{
//             System.out.print("   ");
//         }
//     }
//     System.out.println();
// }