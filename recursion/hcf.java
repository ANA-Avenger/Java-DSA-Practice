public class hcf {
    public static int gcd(int n, int m){
        if(n==0) return m;
        return gcd(m%n, n);
    }
    public static void main(String[] args) {
        
        System.out.print(gcd(12,16));
    }
}
// int min = Math.min(n, m);

        // int max = 0;
        // for (int i = 1; i <= min; i++) {
        //     if (n % i == 0 && m % i == 0) {
        //         max = i;
        //     }
        // }