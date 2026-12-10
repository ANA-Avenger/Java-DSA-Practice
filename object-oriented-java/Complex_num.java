public class Complex_num {
    static class Complex {
        int x;
        int y;

        Complex(int x, int y) {
            this.x = x;
            this.y = y;
        }

        void print() {
            if (y > 0) System.out.println(x + " + " + y + "i");
            else System.out.println(x + " - " + (-y) + "i");
        }
        void add(Complex z){
            x += z.x;
            y += z.y;
            print();
        }
        void multiply(Complex z){
            x = x*z.x - y*z.y;
            y = y*z.x + x*z.y;
            
        }
    }

    public static void main(String[] args) {
        Complex c1 = new Complex(2, -5);
        Complex c2 = new Complex(7, -3);
        c1.print(); c2.print();
        c1.add(c2);
        c1.multiply(c2);
    }
}
