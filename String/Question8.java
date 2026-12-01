public class Question8 {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Hello");

        sb.append("Hello World");
        System.out.println("After append: " + sb);

        sb.reverse();
        System.out.println("After reverse: " + sb);

        sb.delete(0, 5);
        System.out.println("After delete: " + sb);

        sb.insert(5, "mainsh lisbin ji");
        System.out.println("After insert: " + sb);
    }
}
