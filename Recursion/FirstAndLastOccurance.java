
import java.util.Scanner;

class FirstAndLastOccurance{
    public static int first = -1;
    public static int last = -1;

    public static void firstAndLastOccurance(String str, int idx, char element) {
        if(idx == str.length()){
            System.out.println("First Occurance is: "+first);
            System.out.println("Last Occurance is: "+last);
            return;
        }
        char currChar = str.charAt(idx);
        if(currChar == element){
            if(first == -1){
                first = idx;
                last = idx;
            }
            else{
                last = idx;
            }
        }
        firstAndLastOccurance(str, idx+1, element);
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String: ");
        String str = sc.next();
        firstAndLastOccurance(str, 0, 'a');
    }
}