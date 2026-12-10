import java.util.Scanner;
class min_element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int arr[]= new int[n];
        System.out.print("Enter elements: ");
        for(int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        int min = arr[0];
        for(int i=0; i<n; i++){
            if(arr[i]<min){
                min = arr[i];
            }
        }System.out.println("MIN element is: "+min);
        sc.close();
    }
}