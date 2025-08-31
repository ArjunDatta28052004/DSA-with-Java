
import java.util.Stack;

public class QueueUsingStack{
    static Stack<Integer> a = new Stack<>(); 
    static Stack<Integer> b = new Stack<>();
    static class queueUsingStack{
        public static boolean isEmpty(){
            return a.isEmpty();
        }
        public static void enqueue(int n){
            while(!a.isEmpty()){
                b.push(a.pop());
            }
            a.push(n);
            while(!b.isEmpty()){
                a.push(b.pop());
            }
        }
        public static int dequeue(){
            return a.pop();
        }
        public static int peek(){
            return a.peek();
        }
    }


    public static void main(String[] args) {
        queueUsingStack q = new queueUsingStack();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.dequeue();
        }

    }
}