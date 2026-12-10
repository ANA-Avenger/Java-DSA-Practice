public class print_upto_1 {
    public static void main(String[] args) {
        printUptoOne(10);
        
    }
    public static void printUptoOne(int n){
        if(n==0) return;
        System.out.print(n+" ");
        printUptoOne(n-1);
    } 
}
