
import java.util.Scanner;

class LinearSearch{
    public static void linearSearch(int a[], int key){
        for(int i=0; i<a.length; i++){
            if(key==a[i]){
                System.out.println("Key Found at Index: "+ i);
            }
        }
    }
    public static void main(String[] args) {
        System.out.print("Enter the length of the array: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the Key: ");
        int key = sc.nextInt();
        linearSearch(arr, key);
    }
}