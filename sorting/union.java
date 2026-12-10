import java.util.ArrayList;
import java.util.Arrays;

public class union {
    public static void main(String[] args) {
        int[] a = { 1, 4, 2, 3, 6, 9, 8 };
        int[] b = { 5, 10, 11, 7 };
        Arrays.sort(a);
        Arrays.sort(b);
        ArrayList<Integer> ans = new ArrayList<>();
        int n1 = a.length;
        int n2 = b.length;
        int i = 0;
        int j = 0;
        while (i < n1 && j < n2) {
            if (a[i] == b[j]) {
                ans.add(a[i]);
                int current = a[i];

                while (i < n1 && a[i] == current)
                    i++;
                while (j < n2 && b[j] == current)
                    j++;
            }

            else if (a[i] < b[j]) {
                ans.add(a[i]);
                int current = a[i];
                while (i < n1 && a[i] == current)
                    i++;
            }

            else {
                ans.add(b[j]);
                int current = b[j];
                while (j < n2 && b[j] == current)
                    j++;
            }
        }

        while (i < n1) {
            ans.add(a[i]);
            int current = a[i];
            while (i < n1 && a[i] == current)
                i++;
        }

        while (j < n2) {
            ans.add(b[j]);
            int current = b[j];
            while (j < n2 && b[j] == current)
                j++;
        }
        System.out.println(ans);

    }
}
