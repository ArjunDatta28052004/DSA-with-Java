
import java.util.ArrayList;

public class RootToLeaf{
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node insert(Node root, int val){
        if(root == null){
            root = new Node(val);
            return root;
        }
        if(root.data>val){
            root.left=insert(root.left, val);
        }
        else{
            root.right = insert(root.right, val);
        }
        return root;

    } 
    public static void inOrder(Node root){
        if(root == null){
            return;
        }
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    public static void printRoot2Leaf(Node root, ArrayList<Integer> path){
        if(root == null){
            return;
        }

        path.add(root.data);
        if(root.left == null && root.right==null){
            printPath(path);
        }
        else{
            printRoot2Leaf(root.left, path);
            printRoot2Leaf(root.right, path);       
        }
        
        path.remove(path.size()-1);
    }
    public static void printPath(ArrayList<Integer> path){
        for (int idx = 0; idx < path.size(); idx++) {
            System.out.print(path.get(idx)+" -> ");
        }
        System.out.println();
    }

    public static void main(String args[]){
        int val[] = {3,1,4,6,2,5,7};
        Node root = null;
        for(int i=0; i<val.length; i++){
            root = insert(root, val[i]);
        }
        inOrder(root);
        System.out.println();
        printRoot2Leaf(root, new ArrayList<>());

    }
}