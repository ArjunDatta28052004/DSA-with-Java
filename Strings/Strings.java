
import java.util.Scanner;

class Strings{

    public static void main(String[] args) {
        //String declaration
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter you name: ");
        String firstName = sc.next();

        System.out.println("Your name is: "+ firstName);

        //concatenation
        String lastName = "Datta";
        String fullName = firstName +" "+ lastName;

        System.err.println("Full name is: "+ fullName);
        System.err.println(fullName.length());

        // charAt --> print char at each String
        for (int i = 0; i < fullName.length(); i++) {
            System.out.println(fullName.charAt(i));
        }

        // compare
        String name1 = "Tony";
        String name2 = "Arjun";
        if(name1.compareTo(name2)==0){
            System.out.println("Strings are Equal");
        }
        else if(name1.compareTo(name2)<0){
            System.out.println("Name 1 is Lesser than Name 2");
        }
        else{
            System.err.println("Name 1 is Greater than Name 2");
        }

        // substring
        String sentence = "My name is Arjun";
        String name = sentence.substring(11, sentence.length());
        System.out.println(name);
        
    }
}