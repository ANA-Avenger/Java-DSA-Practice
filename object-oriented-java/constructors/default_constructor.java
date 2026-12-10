// import java.sql.Struct;
// import java.util.*;
public class default_constructor {
    
    public static class Car{
        int seats;
        String name;
        Double length;
        Car(int a, String s, Double b){
            seats = a;
            name = s;
            length = b;
        }
        void print(){
            System.out.println(seats+" "+name+" "+length);
        }
    }
    public static void main(String[] args) {
        Car c1 = new Car(5,"Tiago",3.99);
        c1.print();
    }
}
