public class passToMethods {
    public static class car {
        String brand;
        int engine;
        String colour;
        Double price;

        void print() { // public static void print()
            System.out.println(brand + " " + engine + " " + colour + " " + price + " ");
        }
    }

    public static void main(String[] args) {
        car c1 = new car();
        c1.brand = "Tata";
        c1.engine = 1200;
        c1.colour = "Blue";
        c1.price = 7.2;
        change(c1);
        System.out.println(c1.engine);
        c1.print();
    }

    public static void change(car c) {
        c.engine = 1199;
    }
}