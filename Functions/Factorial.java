
import java.util.Scanner;

class Factorial{
    public static int fact(int n) {
        if(n==1 || n==0){
            return 1;
        }
        else{
            return n * fact(n-1);
        }
        
    }
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int factorial = fact(n);
        System.out.println("Factorial of "+ n + " is: " + factorial);
    }
}