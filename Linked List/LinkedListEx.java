class LinkedListEx{
    Node head;
    class Node{
        String data;
        Node next;

        Node(String data){
            this.data = data;
            this.next = null;
        }
    }

    // add --> first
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

    // print LL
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
    //delete --> first
    public void deleteFirst(){
        if(head == null){
            System.out.println("List is empty");
        }
        Node currNode = head;
        head = head.next;
        currNode.next = null;
    }

    // delete last element
    public void deleteLast(){
        if(head == null){
            System.out.println("List is emoty");
        }
        Node currNode = head;
        Node prevNode = null;
        while(currNode.next!=null){
            prevNode = currNode;
            currNode = currNode.next;
        }
        prevNode.next = null;

    }

    public static void main(String[] args) {

        LinkedListEx list = new LinkedListEx();
        list.addFirst("12");
        list.addLast("ar");
        list.addFirst("da");
        list.printList();
        list.addLast("List");
        list.printList();
        list.deleteFirst();
        list.printList();
        list.deleteLast();
        list.printList();
    }
}