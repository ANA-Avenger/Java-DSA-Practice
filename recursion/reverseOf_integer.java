public class reverseOf_integer {
    public static void main(String[] args) {
        System.out.println(rev(3745, 0));
    }
    public static int rev(int n,int r){
        if(n==0) return r;
        
        return rev(n/10, r*10+n%10);
    }
}
