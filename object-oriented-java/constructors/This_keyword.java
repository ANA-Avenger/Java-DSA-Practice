public class This_keyword {
    public static class Car{
        int price;
        String name;
        Car(int price, String name){
            this.price = price;     //price = price; //cannpt be recognised by java
            this.name = name;       //name = name;
            
        }
        void print(){
            System.out.println(name+" "+ price);
        }
    }
    public static void main(String[] args) {
        Car c1 = new Car(700000, "tiago");
        c1.print();
    }
}
