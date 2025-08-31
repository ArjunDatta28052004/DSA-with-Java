
import java.util.Scanner;

class Array{

    public static void main(String[] args) {
        int[] marks = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks of students: ");
        for(int i=0; i<marks.length; i++){
            marks[i] = sc.nextInt();
        }
        for(int i=0; i<marks.length; i++){
            System.out.print(marks[i]+ " ");
        }
        
    }
}