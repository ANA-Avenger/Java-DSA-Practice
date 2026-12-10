import java.util.Scanner;
public class basic_loop {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String i = sc.nextLine();
        System.out.print("Number of times u want to print: ");
        int n = sc.nextInt();
        sc.close();
        for(int a=1; a<=n; a++){
            System.out.println(i);
        }
    }
}
