import java.util.Arrays;

public class anagram {
    public boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length())
            return false;

        char[] s3 = s1.toCharArray();
        Arrays.sort(s3);
        char[] s4 = s2.toCharArray();
        Arrays.sort(s4);
        String s5 = s3.toString();
        String s6 = s4.toString();
        if (s5.equals(s6))
            return true;

        return false;
    }

    public static void main(String[] args) {
        String s1 = "anagram";
        String s2 = "nagaram";

    }
}
