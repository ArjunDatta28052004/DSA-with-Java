
import java.util.HashSet;

public class IntersectionOfArrays{
    public static void intersectionOfArrays(int arr1[], int arr2[]) {
        HashSet<Integer> set = new HashSet<>();
        for(int i: arr1){
            set.add(i);
        }
        int count = 0;
        for(int i: arr2){
            if(set.contains(i)){
                count++;
                set.remove(i); // in case of duplicate element
            }
        }

        System.out.println(count);


    }

    public static void main(String[] args) {
        int arr1[] = {7,3,9};
        int arr2[] = {6,3,9,2,9,4};
        intersectionOfArrays(arr1, arr2);
    }
}