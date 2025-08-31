

public class StartsWith{
    static class Node{
        Node[] children;
        boolean eow;
        public Node(){
            children = new Node[26];
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
            eow = false;
        }
    }
    static Node root = new Node();

    public static void insert(String key){
        Node curr = root;
        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            if(i == key.length() -1){
                curr.children[idx].eow = true;
            }
            curr = curr.children[idx];
        }
    }

    public static boolean startsWith(String key){
        Node curr = root;
        for(int i=0; i<key.length(); i++){
            int idx = key.charAt(i) - 'a';
            if(curr.children[idx] == null){
                return false;
            }
            if(i == key.length()-1){
                return true; // similar to search() but doesnt checks for eow
            }
            curr = curr.children[idx];
        }
        return false;

    }
    public static void main(String[] args) {
        String words[] = {"i","apple","sam","samsung","mobile"};
        for(String i: words){
            insert(i);
        }
        String prefix = "app";
        System.out.println(startsWith(prefix));

    }
}