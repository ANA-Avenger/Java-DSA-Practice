public class to_compare {

    public static int compare_to(String a, String b) {

        int n1 = a.length();
        int n2 = b.length();

        int n = Math.min(n1, n2);

        for (int i = 0; i < n; i++) {

            if (a.charAt(i) != b.charAt(i)) {
                return a.charAt(i) - b.charAt(i);
            }
        }

        return n1 - n2;
    }

    public static void main(String[] args) {

        String a = "applied";
        String b = "appli";

        int result = compare_to(a, b);

        System.out.println(result);
    }
}
