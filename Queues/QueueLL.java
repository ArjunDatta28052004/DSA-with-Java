public class QueueLL{
    static queueLL head;
    static queueLL tail;
    static class queueLL{
        int data;
        queueLL next;

        queueLL(int n) {
            this.data = n;
            this.next =null;
        }

        
        
    }
    // add elements
            public static void enqueue(int data){
                queueLL node = new queueLL(data);
                if(head == null){
                    head = node;
                    tail = node;
                }
                tail.next = node;
                tail = node;


            }

            // dequeue
            public static int dequeue(){
                if(head==null){
                    return -1;
                }
                if(head == tail){
                    tail = null;
                }
                int result = head.data;
                head = head.next;
                return result;
            }

            // peek
            public static int peek(){
                if(head == null){
                    return -1;
                }
                return head.data;
            }
    public static void main(String[] args) {
        QueueLL q = new QueueLL();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        while(head!=null){
            System.out.println(q.peek());
            q.dequeue();
        }
    }
}