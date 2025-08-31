class Pallindromes{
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
    public Node reverseLL(Node head) {
        Node prevNode = null;
        Node currNode = head;
        Node nextNode;
        while (currNode != null) {
            nextNode = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;
        }
        return prevNode;
    }
    public void checkPallindrome(){
        if(head == null || head.next==null){
            System.out.println("Pallindrome");
            return;
        }
        // Find middle
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        Node head2 = reverseLL(slow);

        Node currNode1 = head;
        Node currNode2 = head2;
        while(currNode2!=null){
            if(!currNode1.data.equals(currNode2.data)){
                System.out.println("Not Palindrome");
                return;
                
            }
            currNode1 = currNode1.next;
            currNode2 = currNode2.next;
        }
        System.out.println("Pallindrome");


        
    }

    public static void main(String[] args) {
        Pallindromes ll = new Pallindromes();
        ll.addFirst("a");
        ll.addLast("b");
        ll.addLast("b");
        // ll.addLast("a");
        ll.printList();
        ll.checkPallindrome();
        
    }
}