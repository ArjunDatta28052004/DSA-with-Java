// Strings are immutable so we use StringBuilder
class StringBuilders{
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);

        // chat at index 0
        System.out.println(sb.charAt(0));

        //set char at index
        sb.setCharAt(0, 'P');
        System.out.println(sb);

        // insert at index
        sb.insert(0, 'S');
        sb.insert(3, 'n');
        System.out.println(sb);

        // delete from string
        sb.deleteCharAt(3);
        System.out.println(sb);
        System.out.println(sb.length());


    }
}