public class duplicate_ele {
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static int findDuplicate(int[] arr) {
        int i = 0;

        while (i < arr.length) {
            int idx = arr[i] - 1;
            if (arr[i] == i + 1) {
                i++;
            } else if (arr[idx] == arr[i]) {
                return arr[i];
            } else {
                swap(arr,  idx,i);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = { 5, 2, 4, 6, 1, 4, 3 };
        System.out.println(findDuplicate(arr));
    }
}
