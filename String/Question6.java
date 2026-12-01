//6. Write a program to demonstrate the `delete()` method.
public class Question6 {
    public static void main (String [] args){
        StringBuilder sb = new StringBuilder("Hello World");
        sb.delete(0, 5);
        System.out.println(sb);
    }
}