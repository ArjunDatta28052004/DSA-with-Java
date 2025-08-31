class LoopsInLL{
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

    // there are methods to find loops --> Floyd's Algorithm or Hare-Turtle Algorithm
    public void llLoops(){
        if(head == null){
            System.out.println("Loop not present");
            return;
        }
        int counter;
        Node currNode = head;
        Node hare = head;
        Node turtle = head;
        while(hare != null && hare.next!=null){
            hare = hare.next.next;
            turtle = turtle.next;
            if(hare.data.equals(turtle.data)){
                System.out.println("Loop Present");
                return;
            }
            
        }
        System.out.println("Loop Not Present");
    }


    public static void main(String[] args) {
        LoopsInLL ll = new LoopsInLL();
        ll.addFirst("a");
        ll.addLast("b");
        ll.addLast("c");
        ll.printList();
        ll.llLoops();
        
    }
}