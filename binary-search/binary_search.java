public class binary_search {
    public static void main(String[] args) {
        int[] nums = { -99, -56, -34, -4, 1, 4, 6, 24, 32, 45, 98, 112, 456 };
        int target = 98;
        int n = nums.length;
        int low = 0;
        int high = n - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (nums[mid] < target) {
                low = mid + 1;
            } else if (nums[mid] > target) {
                high = mid - 1;
            }else{
                System.out.print("Found at index "+ mid);
                break;
            }
        }
    }
}
