public class reverse_arr_recursion {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        reverse(arr, 0, arr.length - 1);
        for (int x : arr) {
            System.out.print(x + " ");
        }
         
    }
    public static int reverse(int[] arr, int i, int j){
        if(i>j) return 0;
        
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        return reverse(arr, i+1, j-1);
        
    }
}
