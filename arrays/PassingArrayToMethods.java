public class PassingArrayToMethods {
    public static void main(String[] args) {
        int[] x= {3,6,7, 2,1 };
        System.out.println(x[2]);
        change(x);
        System.out.println(x[2]);
    }
    public static void change(int[] z) {
        z[2]= 42;
    }
}
