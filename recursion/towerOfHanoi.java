public class towerOfHanoi {
    static int count = 0;

    public static void main(String[] args) {
        hanoi(2, 'A', 'B', 'C');
        System.out.println(count);
    }

    public static void hanoi(int n, char a, char b, char c) {
        if (n == 0)
            return;
        hanoi(n - 1, a, c, b);
        System.out.print(a + "->" + c +" ");
        count++;
        hanoi(n - 1, b, a, c);
    }
}
