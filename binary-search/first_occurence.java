import java.util.Arrays;
public class first_occurence {
    public static void main(String[] args) {
        int[] nums = { 9, 3, 7, 7, 7, 2, 2, 3, 3, 4, 4, 5, 4, 5, 9, 0 };
        Arrays.sort(nums);
        for(int ele: nums) System.out.print(ele+" ");
        int n = nums.length;
        int hi = n-1;
        int low= 0;
        int target = 9;
        int ans = -1;
        while(low<=hi){
            int mid = (low+hi)/2;
            if(nums[mid]==target){
                ans= mid;
                hi = mid-1;
                System.out.println("First occurence at index "+ ans);
                break;
            }
            else if(nums[mid]>target){
                hi = mid -1;
            }else low = mid +1;

        }
    }
}
