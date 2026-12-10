import java.util.ArrayList;
import java.util.Arrays;

public class frst_nd_last_occurence {
    public static void main(String[] args) {
        int[] nums = { 9, 3, 7, 7, 7, 2, 2, 3, 3, 4, 4, 5, 4, 5, 9, 0 };
        Arrays.sort(nums);
        for (int ele : nums)
            System.out.print(ele + " ");
        ArrayList<Integer> ans = new ArrayList<>();
        int n = nums.length;
        int hi = n - 1;
        int low = 0;
        int target = 4;
        int last = -1, first = -1;
        while (low <= hi) {
            int mid = (low + hi) / 2;
            if (nums[mid] == target) {
                first = mid;
                hi = mid - 1;

            } else if (nums[mid] > target) {
                hi = mid - 1;
            } else
                low = mid + 1;
        }
        low = 0;
        hi = n - 1;
        while (low <= hi) {
            int mid = (low + hi) / 2;
            if (nums[mid] == target) {
                last = mid;
                low = mid + 1;
                

            } else if (nums[mid] > target) {
                hi = mid - 1;
            } else
                low = mid + 1;
        }
        ans.add(first);
        ans.add(last);
        System.out.println(ans);
    }
}
