import java.util.Scanner;

class two_sum {
    public static void TwoSum() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of first array: ");
        int n = sc.nextInt();
        System.out.print("Enter length of 2nd array: ");
        int k = sc.nextInt();
        System.out.print("Enter target: ");
        int target = sc.nextInt();
        int[] arr1 = new int[n];
        System.out.println("Enter elements for 1st array: ");
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter elements for 2nd array: ");
        int[] arr2 = new int[k];
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = sc.nextInt();
        }
        if (n != k) {
            System.out.print("Arrays not of same length");
            return;
        }
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] + arr2[j] == target) {
                    System.out.println(arr1[i] + " and " + arr2[j]);
                    return;
                }

            }
        }
    }

    public static void main(String[] args) {
        TwoSum();
    }

}