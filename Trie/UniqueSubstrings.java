
import java.util.ArrayList;


public class UniqueSubstrings{
    static class Node{
        Node[] children;
        boolean eow;
        public Node(){
            children = new Node[26];
            for(int i=0; i<26; i++){
                children[i] = null;
            }
            eow = false;
        }
    }
    static Node root = new Node();
    public static void insert(String key){
        Node curr = root;
        for(int i=0; i<key.length(); i++){
            int idx = key.charAt(i) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            if(i == key.length()-1){
                curr.children[idx].eow =true;
            }
            curr = curr.children[idx];
        }
    }

    // 1. find all suffix of string
    // 2. create a trie from suffix
    // 3. total nodes of trie = count of unique substrings

    public static int uniqueSubstrings(String key){
        ArrayList<String> suffix = new ArrayList<>();
        for(int i=0; i<key.length(); i++){
            suffix.add(key.substring(i));
        }
        for(String i: suffix){
            insert(i);
        }
        return countNodes(root);

    }

    public static int countNodes(Node root){
        if(root == null){
            return 0;
        }
        int count = 0;
        for(int i=0; i<26; i++){
            if(root.children[i] != null){
                count += countNodes(root.children[i]);
            }
        }
        return count+1;
    }



    public static void main(String[] args) {
        String a = "apple";
        System.out.println(uniqueSubstrings(a));
    }
}