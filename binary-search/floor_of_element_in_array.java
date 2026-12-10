public class floor_of_element_in_array {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 10, 10, 12, 15 };
        int n = arr.length;
        int low = 0;
        int x = 5;
        int high = n - 1;
        int idx = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] > x) {
                high = mid - 1;
            } else if (arr[mid] <= x) {
                idx = mid;
                low = mid + 1;
                
            }
        }
        System.out.println(idx);
    }
}
