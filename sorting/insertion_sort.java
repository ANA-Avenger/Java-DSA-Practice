public class insertion_sort {
    public static void main(String[] args) {

        int[] arr = {4, 1, 7, 3, 9, 1, 0, 8};

        int n = arr.length;

        int i = 1;

        while (i < n) {

            int j = i;

            while (j > 0 && arr[j] < arr[j - 1]) {

                int temp = arr[j];
                arr[j] = arr[j - 1];
                arr[j - 1] = temp;

                j--;
            }

            i++;
        }

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}