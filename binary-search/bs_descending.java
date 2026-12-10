public class bs_descending {
    public static void main(String[] args) {
        int[] arr = { 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0 };
        int n = arr.length;
        int high = 0;
        int low = n - 1;
        int target = 3;
        while (high <= low) {
            int mid = (low + high) / 2;
            if (arr[mid] == target) {
                System.out.println(mid);
                break;
            } else if (arr[mid] > target) {
                high = mid + 1;
            } else
                low = mid - 1;
        }
    }
}
