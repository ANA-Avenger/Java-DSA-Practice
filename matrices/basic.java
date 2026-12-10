public class basic {
    public static void main(String[] args) {
        int[][] arr = new int[3][4];
        int rows= arr.length;
        int coloumns = arr[0].length;
        System.out.println(rows+" "+coloumns);
        for(int i=0; i<3;i++){
            for(int j =0; j<4; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
