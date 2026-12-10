import java.util.Arrays;

public class ShallowAndDeepCopy {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        int[] x = arr;
        x[0] = 100;
        System.out.println(arr[0]);

        int[] deep = Arrays.copyOf(arr, arr.length);  //deep copy
        deep[1]= 100;
        System.out.println(deep[1]);
        System.out.println(arr[0]);
    }
}
