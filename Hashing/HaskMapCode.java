
import java.util.*;

public class HaskMapCode{
    static class HashMap<K, V>{ // generics -> can contain any key val pair
        private class Node{
            K key;
            V value;

            public Node(K key, V value){
                this.key = key;
                this.value = value;
            }
        }
        private int n; // n-> nodes
        private int N; // N-> buckets
        private LinkedList<Node> buckets[]; // N -> buckets.length

        @SuppressWarnings("unchecked")
        public HashMap(){
            this.N = 4;
            this.buckets = new LinkedList[4];
            for (int i = 0; i < 4; i++) {
                this.buckets[i] = new LinkedList<>(); // creating blank LL at every point of the bucket
            }
        }
        
        // hash function
        private int hashFunction(K key){
            int bi = key.hashCode();
            return Math.abs(bi) % N; // always between 0 - (N - 1)
        }

        // search in LL
        private int searchInLL(K key, int bi){
            LinkedList<Node> ll = buckets[bi];
            int di = 0;
            for(int i=0; i<ll.size(); i++){
                if(ll.get(i).key == key){
                    return i; // di
                }
            }

            return -1;
        }

        // rehash funtion
        private void rehash(){
            LinkedList<Node> oldBucket[] = buckets;
            buckets = new LinkedList[N*2];
            for(int i =0; i<N*2; i++){
                buckets[i] = new LinkedList<>();
            }
            for(int i = 0; i < oldBucket.length; i++) {
                LinkedList<Node> ll = oldBucket[i];
                for(int j=0; j<ll.size();j++){
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }

        public void put(K key, V value){
            int bi = hashFunction(key); // bucket index
            int di = searchInLL(key, bi); // data index
            
            if(di == -1){ // data doesnt exist
                buckets[bi].add(new Node(key, value));
                n++;
            }else{// key exist
                Node data = buckets[bi].get(di);
                data.value = value;
            }

            double lambda   = (double)n/N;
            if(lambda>2.0){
                // rehashing
                rehash();
            }
        
        }
        public V get(K key){
            int bi = hashFunction(key); // bucket index
            int di = searchInLL(key, bi); // data index
            
            if(di == -1){ // data doesnt exist
                return null;
            }else{// key exist
                Node data = buckets[bi].get(di);
                return data.value;
            }
        }

        public boolean containsKey(K key){
            int bi = hashFunction(key); // bucket index
            int di = searchInLL(key, bi); // data index
            
            if(di == -1){ // data doesnt exist
                return false;
            }else{// key exist
                return true;
            }
        }

        public V remove(K key){
            int bi = hashFunction(key); // bucket index
            int di = searchInLL(key, bi); // data index
            
            if(di == -1){ // data doesnt exist
                System.out.println("Key doesn't exist");
                return null;
            }else{// key exist
                Node data = buckets[bi].remove(di);
                n--;
                return data.value;
            }
        }

        public boolean isEmpty(){
            return n==0;
        }

        public ArrayList<K> keySet(){
            ArrayList<K> keys = new ArrayList<>();

            for(int i=0;i<buckets.length;i++){ // bi
                LinkedList<Node> ll = buckets[i];
                for(int j=0; j<ll.size(); j++){ // di
                    Node node = ll.get(j);
                    keys.add(node.key);
                }
            }
            return keys;
        }


    }

    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("India", 150);
        map.put("China", 200);
        map.put("USA", 50);
        ArrayList<String> keys = map.keySet();
        for(int i=0; i<keys.size(); i++){
            System.out.println(keys.get(i)+" "+map.get(keys.get(i)));
        }
        map.remove("India");
        System.out.println(map.get("India"));
    }
}