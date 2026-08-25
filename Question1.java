import java.util.Scanner;
class Account{
    double balance;
    void deposite (double amount){
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("amount deposite succesfully.")
            
        }else{
            system.out.println("invalid deposit succesfully");
        }
    }
}
void withdraw(double amount){
    if (amount <= 0 ){
        System.out.println("invalid withdrawl amount");

    }else if ( amount > balance ) {
        System.out.println("insufficent Balance")

    }else
    {
        System.out.println("Amount withdrawn succesfully")
    }
}

void displayBalance(){

    System.out.println("current balance:Rs" + balance);
}

 public class Question{
    public static void main (String{} args){
        double amount;
        system.out.println("Enter The amount");
        Scanner input = new Account();

        System.out.print("Enter deposite amount");
        double depositeAmount = input.nextDouble();

        account.deposite(depositeAmount);
        account.displayBlancec();

        System.out.print("Enter Withrawamount")
        double withdrawAmount = input.nextdouble();
        
        account.withdraw(withdrawAmount);
        account.displaybalance();
    }
}