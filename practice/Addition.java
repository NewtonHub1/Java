// 9. **Addition of Two Numbers:** Accept two numbers from the user and display their sum
import java.util.Scanner;
public class Addition {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number:");
        int b = sc.nextInt();



        int sum = a + b;

        
        
        System.out.println("The sum is: " + sum);

    }
}