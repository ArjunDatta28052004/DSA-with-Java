
import java.util.Scanner;

class ReverseString{
    public static void reverseString(String a, int index) {
        if(index==0){
            System.out.print(a.charAt(index));
            return;
        }
        System.out.print(a.charAt(index));
        reverseString(a, index-1);
    }
    public static void main(String[] args) {
        System.out.print("Enter the word: ");
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int n = str.length()-1;
        reverseString(str, n);
        
    }
}