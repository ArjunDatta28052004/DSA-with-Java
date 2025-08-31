import java.util.*;

class Conditions{
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if(age > 18){
            System.out.println("You are eligible to vote.");
        } else{
            System.out.println("You are not eligible to vote.");
        } 
        System.out.println("Enter a button number (1, 2 or 3): ");
        int button = sc.nextInt();
        switch(button){
            case 1:
                System.out.println("Hello");
                break;
            case 2:
                System.out.println("Namaste");
                break;
            case 3:
                System.out.println("Bonjour");
                break;
            default:
                System.out.println("Invalid button");
                break;
        }

    }
}