
import java.util.Scanner;

class TwoDArray{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();
        System.err.print("Enter the number of Columns: ");
        int col = sc.nextInt();
        int[][] arr = new int[rows][col];
        System.out.println("Enter the elements of the Array: ");
        for (int i = 0; i < rows; i++) {
            for(int j=0; j<col; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("2D representation of the array is: ");
        for (int i = 0; i < rows; i++) {
            for(int j=0; j<col; j++){
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }
        System.out.print("Enter the Key value: ");
        int key = sc.nextInt();
        for (int i = 0; i < rows; i++) {
            for(int j=0; j<col; j++){
                if(key==arr[i][j]){
                    System.out.println("Key found at "+i+" row and "+j+" Column");
                }
            }
        }
    }
}