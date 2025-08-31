class NthNodeFromLast{
    Node head;
    class Node{
        String data;
        Node next;
        Node(String data){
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

    // remove nth node from last
    public void removeNthNode(int n){
        Node currNode = head;
        if(head == null){
            System.out.println("No Nodes in LL");
            
        }
        int counter = 0;
        while(currNode!=null){
            currNode = currNode.next;
            counter++;
        }
        currNode = head;
        Node prevNode = null;
        while(currNode != null && counter!=n){
            prevNode = currNode;
            currNode = currNode.next;
            counter--;
        }
        prevNode.next = currNode.next;

    }


    public static void main(String[] args) {
        NthNodeFromLast ll = new NthNodeFromLast();
        ll.addFirst("a");
        ll.addFirst("b");
        ll.addLast("c");
        ll.printList();
        ll.removeNthNode(1);
        ll.printList();
        
    }
}