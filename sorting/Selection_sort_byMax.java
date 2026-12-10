public class Selection_sort_byMax {
    public static void main(String[] args) {
        int[] arr = { 7, 3, 4, 7, 8, 1 };
        int n = arr.length;
        for (int i = n - 1; i >= 0; i--) {
            int max = arr[0];
            int maxIdx = 0;
            for (int j = i; j >= 0; j--) {
                if (arr[j] > max) {
                    max = arr[j];
                    maxIdx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[maxIdx];
            arr[maxIdx] = temp;
        }
        for (int ele : arr)
            System.out.print(ele + " ");
    }
}
