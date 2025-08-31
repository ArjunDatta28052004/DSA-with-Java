
public class TrieIntro{
    // defining a trie datastructure
    static class Node{
        Node[] children;
        boolean eow; // end of word
        public Node(){
            children = new Node[26]; // a to z
            for(int i =0; i<26;i++){
                children[i] = null;
            }
            eow = false;
        }
    }   
    static Node root = new Node(); // root node always empty

    // insert in trie - O(L) --> length of string
    // iterate through each word
    // if letter exist in children - no action
    // else - create new node
    public static void insert(String word){
        Node curr = root;
        for(int i = 0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null){
                // add new node
                curr.children[idx] = new Node();
            }
            if(i==word.length()-1){
                curr.children[idx].eow = true;
            }
            curr = curr.children[idx];
        }
    }

    // search in Trie -> O(L)
    public static boolean search(String key){
        Node curr = root;
        for(int i=0; i<key.length(); i++){
            int idx = key.charAt(i) - 'a';
            if(curr.children[idx] == null){
                return false;
            }
            if(i == key.length()-1 && curr.children[idx].eow == false){
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }

    public static void main(String[] args) {
        String words[] = {"the","a","there","their","any"};
        for(String i: words){
            insert(i);
        }
        System.out.println(search("the"));
        System.out.println(search("thor"));
        System.out.println(search("there"));

    }
}