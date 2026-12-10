public class sort_array {
    public static void main(String[] args) {
        int[] arr= {3,1,5,2,7,0,4,6};
        int i=0;
        while(i< arr.length){
            if(arr[i]==i) i++;
            else{
                int idx = arr[i];
                swap(arr, arr[idx],arr[i] );
            }
        }
        for(int x : arr) {
            System.out.print(x + " ");
        }
    }
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
