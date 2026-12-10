import java.util.Scanner;
public class quadrant {
    public static void main(String[]args){
        Scanner a = new Scanner(System.in);
        System.out.println("Enter x: ");
        double x = a.nextDouble();
        Scanner b = new Scanner(System.in);
        System.out.println("Enter y: ");
        double y = b.nextDouble();
        if((x==0) && (y==0)){
            System.out.println("The point is at origin");
        }
        else if((x==0)){
            System.out.println("Point is on y axis");
        }
        else if(y==0){
            System.out.println("Point is on x axis: ");
        }
        else if((x>0) && (y>0)){
            System.out.println("1st Quadrant");
        }
        else if((x<0) && (y<0)){
            System.out.println("3rd quadrant");
        }
        else if((x>0) && (y<0)){
            System.out.println("4th quadrant");
        }
        else if((x<0) && (y>0)){
            System.out.println("2nd quadrant");
        }
        a.close();
        b.close();

    }
}
