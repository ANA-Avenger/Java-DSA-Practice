import java.util.Arrays;

public class common_elements {
    public static void main(String[] args) {
        int[] a = { 2, 4, 5, 2, 7, 3, 3, 9, 8 };
        int[] b = { 4, 4, 3, 3, 2, 2, 6, 8, 2, 1 };
        Arrays.sort(a);
        Arrays.sort(b);
        int n1 = a.length;
        int n2 = b.length;
        int i = 0;
        int j = 0;
        
        while (i < n1 && j < n2) {
            if (a[i] == b[j]){
                System.out.print(a[i]+" ");
                int current = a[i];
                while (i < n1 && a[i] == current) i++;
                while (j < n2 && b[j] == current) j++;
            }
            else if(a[i]>b[j]){
                j++;
            }
            else if(b[j]>a[i]){
                i++;
            }
        }
    }
}
