class ReverseLL{
    Node head;

    class Node{
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
        
    }
        public void addFirst(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // add --> last
    public void addLast(String data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node currNode = head;
        while(currNode.next != null){
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }

    public void reverseLL(){
        Node prevNode = null;
        Node currNode = head;
        Node nextNode = null;
        if(head == null){
            System.out.println("No element in the list");
            return;
        }
        while(currNode.next != null){
            nextNode = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;

        }
        currNode.next = prevNode;
        head = currNode;

    }

    public void printList(){
        Node currNode = head;
        if(head == null){
            System.out.println("List is Empty");
            return;
        }
        while(currNode.next!=null){
            System.out.print(currNode.data+" -> ");
            currNode = currNode.next;
        }
        System.out.print(currNode.data+" -> null");
        System.out.println();

    }

    public static void main(String[] args) {
        ReverseLL LL = new ReverseLL();
        LL.addFirst("12");
        LL.addLast("33");
        LL.addFirst("21");
        LL.printList();
        LL.reverseLL();
        LL.printList();

    }
}