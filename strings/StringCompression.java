public class StringCompression {
    public int compress(char[] arr) {
        
        int i=0, j=0;
        while(j<arr.length){
            int count =0;

            while(j< arr.length && arr[j]== arr[i] ){
                j++;
            }
            count = j-i;
            i=j;
            return arr[i]+count;
        }return 1;
    }
    public static void main(String[] args) {
        
    }   
}
