public class two_pointer_method {
    public static void swap(int[] arr, int i, int j){
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        }
    public static void two_pointer(int[] arr){
        int n = arr.length;
        int i = 0;
        int j = n-1;
        for(i=0; i<arr.length; i++){
            if(i==0 && j==1) swap(arr, i, j);
        }
    }
    public static void main(String[] args) {
        
    }
}
