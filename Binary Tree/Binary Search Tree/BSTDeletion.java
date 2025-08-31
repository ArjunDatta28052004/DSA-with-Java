



public class BSTDeletion{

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
    // delete a node
    public static Node delete(Node root, int key){
        if(root.data>key){
            root.left = delete(root.left, key);
        }
        else if(root.data<key){
            root.right = delete(root.right, key);
        }
        else{ // root.data == key
            // case 1: leaf node
            if(root.left == null && root.right==null){
                return null;
            }

            //case 2: having 1 child
            if(root.left == null){
                return root.right;
            }
            else if(root.right==null){
                return root.right;
            }

            // case 3: node with 2 child nodes
            Node IS = inorderSuccessor(root.right);
            root.data = IS.data;
            root.right = delete(root.right, IS.data);
        }
        return root;
    }
    public static Node inorderSuccessor(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;

    }

    public static void main(String[] args) {
        int val[] = {3,1,4,6,2,5};
        Node root = null;
        for(int i=0; i<val.length; i++){
            root = insert(root, val[i]);
        }
        inOrder(root);
        System.out.println();
        delete(root, 4);
        inOrder(root);
        
    }
}