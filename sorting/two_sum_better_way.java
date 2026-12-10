import java.util.Arrays;

public class two_sum_better_way {
    public static void main(String[] args) {
        int[] nums = { 5, 2, 7, 1, 0, 3, 2 };
        Arrays.sort(nums);
        int n = nums.length;
        int target = 4;
        int i = 0, j = n - 1;

        while (i < j) {
            if (nums[i] + nums[j] == target) {
                System.out.println(nums[i] + " and " + nums[j]);
                break;
                }
            else if (nums[i] + nums[j] > target) {
                j--;
            }
            else if(nums[i]+ nums[j] < target){
                i++;
            }
            
        }
    }
}
