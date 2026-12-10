public class peak_in_mountain_arr {
    public static void main(String[] args) {
        int[] arr = { 0, 4, 9, 12, 18, 6, 2, 1 };
        int n = arr.length;
        int low = 1;
        int high = n - 2;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
                System.out.println("peak is at index " + mid);
                break;
            } else if (arr[mid - 1] < arr[mid] && arr[mid + 1] > arr[mid]) {
                low = mid + 1;
            } else
                high = mid - 1;
        }
    }
}
