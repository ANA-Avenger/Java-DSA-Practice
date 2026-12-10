import java.util.Scanner;
// import java.util.Arrays;

public class search_in_array {
    public static void search_array() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of array: ");
        int n = sc.nextInt();
        System.out.print("enter number you want to search: ");
        int k = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int j = 0; j < n; j++) {
            if (arr[j] == k) {
                System.out.print("Number found at index " + j);    
                break;            
            }
        
        }sc.close();
    }

    public static void main(String[] args) {
        search_array();
    }
}
