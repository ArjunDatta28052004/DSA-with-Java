
class IsSubtree{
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
    static class BinaryTree{
        static int idx = -1;
        public static Node buildTree(int arr[]){
            idx++;
            if(arr[idx]==-1){
                return null;
            }
            Node newNode = new Node(arr[idx]);
            newNode.left = buildTree(arr);
            newNode.right = buildTree(arr);

            return newNode;

        }
    }
    public static boolean isIdentical(Node root, Node subroot){
        if(root == null && subroot==null){
            return true;
        }
        if(root == null || subroot==null){
            return false;
        }
        if(root.data == subroot.data){
            return isIdentical(root.left, subroot.left) && isIdentical(root.right, subroot.right);
        }
        return false;
        
    }

    public static boolean isSubtree(Node root, Node subroot){
        if(subroot==null){
            return true;
        }
        if(root == null){
            return false;
        }
        
        if(isIdentical(root, subroot)){
            return true;
        }
        
        return isSubtree(root.left, subroot) || isSubtree(root.right, subroot);

    }

    public static void main(String[] args) {
        int nodes1[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        int nodes2[] = {6,1,7,-1,-1,5,-1,-1,3,-1,6,-1,-1};

        BinaryTree tree = new BinaryTree();
        BinaryTree.idx = -1;
        Node root1 = tree.buildTree(nodes1);
        BinaryTree.idx = -1;
        Node root2 = tree.buildTree(nodes2);
        System.out.println(isSubtree(root1, root2));
        
    }
}