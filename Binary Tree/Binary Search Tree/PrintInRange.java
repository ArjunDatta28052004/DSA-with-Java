public class PrintInRange{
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

    // print in range
    public static void printInRange(Node root, int x, int y){
        if(root == null){
            return;
        }
        if(root.data >= x && root.data<=y){
            printInRange(root.left, x, y);
            System.out.print(root.data+ " ");
            printInRange(root.right, x, y);
        }
        else if(root.data >= y){
            printInRange(root.left, x, y);
        }
        else{
            printInRange(root.right, x, y);
        }
    }

    public static void main(String[] args) {
        int val[] = {3,1,4,6,2,5,7};
        Node root = null;
        for(int i=0; i<val.length; i++){
            root = insert(root, val[i]);
        }
        inOrder(root);
        System.out.println();
        printInRange(root, 5, 6);
    }
}