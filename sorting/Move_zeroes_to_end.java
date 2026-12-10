public class Move_zeroes_to_end {
    public static void main(String[] args) {
        int[] nums = { 3, 0, 5, 1, 0, 7, 0, 3, 0 };
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] == 0) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;

                }
            }

        }
        for (int ele : nums)
            System.out.print(ele + " ");
    }
}
