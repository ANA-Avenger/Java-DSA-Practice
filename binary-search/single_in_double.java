public class single_in_double {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 2, 2, 5, 6, 6, 7, 7, 8, 8 };
        int n = arr.length;
        if (n == 1)
            System.out.println(arr[0]);
        if (arr[0] != arr[1])
            System.out.println(arr[0]);
        if (arr[n - 1] != arr[n - 2])
            System.out.println(arr[n - 1]);
        int low = 0;
        int high = n - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] != arr[mid + 1] && arr[mid] != arr[mid - 1])
                System.out.println(arr[mid]);
            int f = mid, s = mid;
            if (arr[mid] == arr[mid - 1]) {
                f = mid - 1;
            } else
                s = mid + 1;
            if (f % 2 == 0) {
                low = s + 1;
            } else
                high = f - 1;
            System.out.println(mid);
            break;
        }
    }
}
