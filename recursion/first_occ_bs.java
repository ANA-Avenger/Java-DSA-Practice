public class first_occ_bs {
    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 4, 4, 7, 8};
        int target = 4;

        System.out.println(first_occurence(arr, target, -1, 0, arr.length - 1));
    }

    public static int first_occurence(int[] arr, int target, int first, int low, int high) {
        if (low > high)
            return first;
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) {
            return first_occurence(arr, target, mid, low, mid - 1);
        } else if (arr[mid] < target)
            return first_occurence(arr, target, mid, mid + 1, high);
        else
            return first_occurence(arr, target, mid, low, mid - 1);
    }
}
