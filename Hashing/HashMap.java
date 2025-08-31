import java.util.*;
public class HashMap{ // internally implemented as  Array if LL

    public static void main(String[] args) {
        // store key-val pair
        java.util.HashMap<String, Integer> map = new java.util.HashMap<>();

        // insertion
        map.put("India", 120);
        map.put("USA", 30);
        map.put("China", 150);

        System.out.println(map);

        map.put("China", 180);
        System.out.println(map); // updates the value

        // search / lookup
        if(map.containsKey("Indo")){
            System.out.println("Present in the Map");
        }
        else{
            System.out.println("Not present in map");
        }

        System.out.println(map.get("China")); // key exist
        System.out.println(map.get("Indo")); // does't exist

        // iteration
        // for(int elem: arr) --> like this syntax
        for(Map.Entry<String, Integer> e: map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        // remove 
        map.remove("China");
        System.out.println(map);
        System.out.println(map.keySet());



    }
}