import java.util.ArrayList;
public class Array_list_basics {
    public static void main(String[] args) {
        ArrayList<Integer> arr= new ArrayList<>();
        arr.add(25);
        arr.add(5);
        arr.add(6);
        arr.add(15);
        arr.add(95);
        System.out.println(arr.get(2));
        System.out.println(arr);
        for(int i=0; i<arr.size(); i++){
            System.out.print(arr.get(i));
        }

    }
}
