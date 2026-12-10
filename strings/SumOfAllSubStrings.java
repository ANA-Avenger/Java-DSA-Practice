import java.util.Scanner;

public class SumOfAllSubStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int sum =0;
        for(int i= 0;i<s.length();i++){
            for(int j=i+1; j<=s.length(); j++){
                String s2= s.substring(i,j);
                sum+= Integer.parseInt(s2);
            }
        }System.out.println(sum);
    }
}
