public class recursion_arrays {
    public static void main(String[] args) {
        int arr[] = { 4, 5, 2, 8, 5, 9, 1 };
        rec(arr, 0);

    }

    public static void rec(int[] arr, int idx) {
        if (idx == arr.length) {
            return;
        }
        System.out.println(arr[idx]);
        rec(arr, idx + 1);
    }
}
