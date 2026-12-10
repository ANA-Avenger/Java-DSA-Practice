public class search_in_2d_arr {
    class Solution {
        public boolean searchMatrix(int[][] arr, int tar) {

            int rows = arr.length;
            int cols = arr[0].length;

            // Start from top-right corner
            int i = 0;
            int j = cols - 1;

            while (i < rows && j >= 0) {

                int current = arr[i][j];

                // Target found
                if (current == tar) {
                    return true;
                }

                // Current value is too big
                // Move left
                if (current > tar) {
                    j--;
                }

                // Current value is too small
                // Move down
                else {
                    i++;
                }
            }

            // Target not found
            return false;
        }
    }

    public static void main(String[] args) {

    }
}
