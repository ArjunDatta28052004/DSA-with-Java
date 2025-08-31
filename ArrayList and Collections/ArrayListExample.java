// Array: fixed and continuous, can store only primitive datatypes
// ArrayList: Size is not fixed and is not continuous, Stored in the heap memory
// some of the operations in the arraylist is 
// add, get, modify, delete/remove, iterate
import java.util.*;

class ArrayListExample{
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<Boolean> list3 = new ArrayList<>();

        // add elements
        list.add(0);
        list.add(2);
        list.add(3);

        System.out.println(list);

        // get element
        int elem = list.get(0);
        System.out.println(elem);

        // add elem in between
        list.add(1, 1);
        System.out.println(list);

        // set element 
        list.set(1, 5);
        System.out.println(list);

        // delete element
        list.remove(3);
        System.out.println(list);

        // size of the arraylist
        int size = list.size();
        System.out.println(size);

        // iterating over arraylist
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i)+" ");
        }
        System.err.println();

        // sorting
        Collections.sort(list);
        System.out.println(list);

    }
}