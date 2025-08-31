
import java.util.Stack;

class PushAtBottom{
    public static void pushAtBottom(int n, Stack<Integer> a) {
        Stack<Integer> s = new Stack<>();
        while(!a.isEmpty()){
            s.push(a.pop());
        }
        a.push(n);
        while(!s.isEmpty()){
            a.push(s.pop());
        }
    }

    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        a.push(1);
        a.push(2);
        a.push(3);
        pushAtBottom(4, a);
        System.out.println(a.pop());
        System.out.println(a.pop());
        System.out.println(a.pop());
        System.out.println(a.pop());

    }
}