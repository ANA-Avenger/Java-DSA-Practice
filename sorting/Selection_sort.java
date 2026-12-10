public class Selection_sort {

    // Returns the index of the minimum element from 'start' to the end
    public static int min(int[] arr, int start) {
        int minIndex = start;

        for (int i = start + 1; i < arr.length; i++) {
            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }
        }

        return minIndex;
    }

    public static void main(String[] args) {

        int[] arr = {3, 5, 1, 9, -2, -5, 0, 2, 4};

        for (int i = 0; i < arr.length - 1; i++) {

            // Find index of the smallest element
            int minIndex = min(arr, i);

            // Swap
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        // Print sorted array
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }
}
// 2nd process:


// public class Selection_sort {

//     public static void selectionSort(int[] arr) {
//         int n = arr.length;

//         for (int i = 0; i < n - 1; i++) {

//             int min = Integer.MAX_VALUE;
//             int minIdx = -1;

//             // Find the minimum element from i to n-1
//             for (int j = i; j < n; j++) {
//                 if (arr[j] < min) {
//                     min = arr[j];
//                     minIdx = j;
//                 }
//             }

//             // Swap the minimum element with arr[i]
//             int temp = arr[i];
//             arr[i] = arr[minIdx];
//             arr[minIdx] = temp;
//         }
//     }

//     public static void main(String[] args) {

//         int[] arr = {5, -2, 6, 7, 2, 0, 7, 2};

//         selectionSort(arr);

//         for (int ele : arr) {
//             System.out.print(ele + " ");
//         }
//     }
// }