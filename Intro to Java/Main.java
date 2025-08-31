import java.util.*;

class Main{
    public static void main(String args[]){
        // Input
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello " + name);

        System.out.print("Enter a:");
        int a = sc.nextInt();
        System.out.print("Enter b:");
        int b = sc.nextInt();
        int sum = a + b;
        System.out.println("Sum: " + sum);

    }
}