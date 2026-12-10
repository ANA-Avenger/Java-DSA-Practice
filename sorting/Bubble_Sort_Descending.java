public class Bubble_Sort_Descending{
    public static void main(String[] args) {
        int[] arr = {4,2 ,6 , 5, 6, 3,5,6,7,2,9,0,2,1,0};
        for(int i = 0; i<arr.length-1; i++){
            int swaps= 0;
            for(int j =0; j<arr.length-1-i; j++){
                if(arr[j+1]> arr[j]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swaps++;
                }
            }if(swaps==0) break;
        }for(int ele:arr) System.out.print(ele+" ");
    }
}