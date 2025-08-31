
import java.util.*;

class Functions{
    // function to print name
    public static void printMyName(String name){
        System.out.println("Name is: "+ name);
    }

    // function to add two numbers
    public static void addTwo(int a, int b) {
        int sum = a + b;
        System.out.println("Sum is: " + sum);
    }

    // multiply two numbers
    public static void multiplyTwo(int a, int b){
        int product = a * b;
        System.out.println("Product is: "+ product);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        printMyName(name);

        System.out.println("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        addTwo(a, b);
        multiplyTwo(a, b);
    }

}