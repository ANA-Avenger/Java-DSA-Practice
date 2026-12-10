public class series {
    public static void main(String[] args) {
        // for(int i=99; i>=0; i-=4){
        //     System.out.print(i+" ");
        // }
        int a= 99, b= 4;
        int n = 10;
        for(int i=n; i>=1; i-- ){
            System.out.print(a+" ");
            a-=b;
        }
    }
}
