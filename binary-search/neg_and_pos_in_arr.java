public class neg_and_pos_in_arr {
    public static void main(String[] args) {
        int[] arr = { -8, -7, -6, -4, -2, -1, 0, 0, 0, 4, 6, 8, 9 };
        int n = arr.length;
        int low = 0;
        int high = n - 1;
        int neg = -1;
        int pos = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] >= 0) {
                high = mid - 1;
            } else if (arr[mid] < 0) {
                neg = mid;
                low = mid + 1;
            }
        }
        low =0;
        high = n-1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] <= 0) {
                low = mid+1;
            } else if (arr[mid] > 0) {
                pos = mid;
                high = mid-1;
            }
        }int negInt = neg+1;
        
        int posInt;
        if(pos == -1) posInt =0;
        else posInt = n-pos;
        System.out.println(Math.max(negInt, posInt));
    }
}
