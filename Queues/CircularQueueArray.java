class CircularQueueArray{

    static class circularQueue{
        static int arr[];
        static int rear = -1;
        static int size;
        static int front = -1;

        public circularQueue(int n) {
            arr = new int[n];
            this.size = n;
        }

        public static boolean isEmpty(){
            return rear == -1 && front == -1;
        }

        public static boolean isFull(){
            return (rear+1) % size == front;
        }
        // enqueue
        public static void add(int data){
            if(isFull()){
                System.out.println("queue is Full");
            }
            if(front == -1){
                front = 0;
            }
            rear++;
            arr[rear] = data;

        }
        // dequeue
        public static int dequeue(){
            if(isEmpty()){
                return -1;
            }
            int result = arr[front];
            if(rear == front){
                rear = -1;
                front = -1;
            }
            else{
                front = (front+1)%size;
            }
            return result;
        }

        // peek
        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            int result = arr[front];
            return result;
        }

        
    }


    public static void main(String[] args) {
        circularQueue q = new circularQueue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        System.out.println(q.dequeue());
        q.add(5);
        System.out.println(q.dequeue());
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.dequeue();
        }


        
    }
}