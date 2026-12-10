import java.util.*;

public class AddTwoArrays {

    public static int[] addArrays(int[] a, int[] b) {

        int i = a.length - 1;
        int j = b.length - 1;

        ArrayList<Integer> ans = new ArrayList<>();
        int carry = 0;

        while (i >= 0 || j >= 0 || carry != 0) {

            int sum = carry;

            if (i >= 0)
                sum += a[i--];

            if (j >= 0)
                sum += b[j--];

            ans.add(sum % 10);
            carry = sum / 10;
        }

        // Reverse the answer
        Collections.reverse(ans);

        // Convert ArrayList to int[]
        int[] result = new int[ans.size()];
        for (int k = 0; k < ans.size(); k++) {
            result[k] = ans.get(k);
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();

        int[] arr1 = new int[n1];

        System.out.println("Enter elements of first array:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();

        int[] arr2 = new int[n2];

        System.out.println("Enter elements of second array:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        int[] result = addArrays(arr1, arr2);

        System.out.println("Result: " + Arrays.toString(result));

        sc.close();
    }
}