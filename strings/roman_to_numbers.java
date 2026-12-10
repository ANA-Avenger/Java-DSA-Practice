public class roman_to_numbers {
    class Solution {
    public int romanToInt(String s) {

        int ans = 0;

        for (int i = 0; i < s.length(); i++) {

            int current = getValue(s.charAt(i));

            // If current value is smaller than next value
            if (i < s.length() - 1 && current < getValue(s.charAt(i + 1))) {
                ans -= current;
            } else {
                ans += current;
            }
        }

        return ans;
    }

    public int getValue(char c) {

        if (c == 'I') return 1;
        if (c == 'V') return 5;
        if (c == 'X') return 10;
        if (c == 'L') return 50;
        if (c == 'C') return 100;
        if (c == 'D') return 500;

        return 1000;
    }
}

    public static void main(String[] args) {

    }
}
