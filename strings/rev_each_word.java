public class rev_each_word {

    public String reverseWords(String s) {

    int n = s.length();
    char[] arr = s.toCharArray();

    int i = 0;
    int j = 0;

    while (j < n) {

        // move j until space
        while (j < n && arr[j] != ' ') {
            j++;
        }

        // reverse arr[i] to arr[j-1]
        int left = i;
        int right = j - 1;

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        // move to next word
        i = j + 1;
        j = i;
    }

    return new String(arr);
}

    public static void main(String[] args) {
        String s = "Java is a language";
        
    }
}
