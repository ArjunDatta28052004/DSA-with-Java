import java.util.LinkedList;

class LLCollection{

    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.addFirst("a");
        list.addFirst("e");
        list.addFirst("i");
        System.out.println(list);
        list.add("o");
        System.out.println(list);

        System.out.println(list.size());

        list.removeFirst();
        System.out.println(list);
        list.removeLast();
        System.out.println(list);
        list.remove();
        System.out.println(list);



    }
}