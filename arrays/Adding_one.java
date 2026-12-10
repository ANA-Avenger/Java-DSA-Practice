import java.util.ArrayList;
import java.util.Scanner;

public class Adding_one {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> arr = new ArrayList<>();

        // Input the digits
        for (int i = 0; i < n; i++) {
            arr.add(sc.nextInt());
        }

        int carry = 1; // We need to add 1

        // Traverse from the last digit
        for (int i = n - 1; i >= 0; i--) {
            int sum = arr.get(i) + carry;

            arr.set(i, sum % 10);
            carry = sum / 10;

            // No carry left, stop
            if (carry == 0) {
                break;
            }
        }

        // If carry still remains, insert it at the beginning
        if (carry == 1) {
            arr.add(0, 1);
        }

        // Print the result
        System.out.println(arr);

        sc.close();
    }
}