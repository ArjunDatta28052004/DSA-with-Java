
import java.util.Scanner;

class Recursion1{
    
    public static void printNum(int n) {
        if(n==0){
            return;
        }
        System.out.println(n);
        printNum(n-1);
        
    }
    public static int firstN(int n){
        if(n==0){
            return 0;
        }
        int sum = n + firstN(n-1);
        return sum;
    }
    
    public static void main(String[] args) {
        System.out.print("Enter the number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printNum(n);
        System.out.println("The sum of first "+n+" Natural Number is: "+firstN(n));
    }
}