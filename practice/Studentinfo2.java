// 8. **Personal Information:** Ask the user to enter their name, age, address, and phone number.
//  Display the entered information.
import java.util.Scanner;
public class Studentinfo2 {
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter you name:");
        String name =sc.nextLine();
        System.out.println("Enter your age :");
        int age =sc.nextInt();
        sc.nextLine(); 
    
        System.out.println("Enter your address:");
        String address =sc.nextLine();
        System.out.println("Enter your phone number:");
        String phone =sc.nextLine();

        System.out.println("Personal Information:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);
        System.out.println("Phone Number: " + phone);

    }
}