// 11. **Student Marks:** Accept marks in five subjects. Calculate and display: -->
    // - Total marks
    // - Average marks
    // - Percentage
import java.util.Scanner;
    public class Studentmarks {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("enter marks of Math: ");
            double math = sc.nextDouble();
            System.out.print("enter marks of Science:");
            double science = sc.nextDouble();
            System.out.print("enter marks of English:");
            double english = sc.nextDouble();
            System.out.print("enter marks of physics:");
            double physics = sc.nextDouble();
            System.out.print("enter marks of chemistry:");
            double chemistry = sc.nextDouble();

        
            double total = math + science + english + physics + chemistry;
         
            double average = total / 5.0;
          
            double percentage = (total / 500.0) * 100;
          
            System.out.println("Total Marks: " + total);
            System.out.println("Average Marks: " + average);
            System.out.println("Percentage: " + percentage + "%");
        }
    }