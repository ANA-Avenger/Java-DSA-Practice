import java.util.ArrayList;
import java.util.List;

public class generate_parantheses {
    public static void parentheses(int n, int l, int r, String s, List<String> ans) {

        if (r == n) {
            ans.add(s);
            return;
        }
        if (l < n)
            parentheses(n, l + 1, r, s + "(", ans);
        if (r < l)
            parentheses(n, l, r + 1, s + ")", ans);
    }

    public static void main(String[] args) {
        List<String> ans = new ArrayList<>();
        parentheses(3, 0, 0, "", ans);
        System.out.println(ans);
    }
}
