
import java.util.Scanner;

class Fibonacci{
    public static int Fib(int n){
        if(n==0 || n ==1 || n==2){
            return 1;
        }

        return Fib(n-1)+Fib(n-2);
    }
    public static void main(String[] args) {
        System.out.print("Enter the number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("The fib of "+n+" is: "+Fib(n));
    }
}