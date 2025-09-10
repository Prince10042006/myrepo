import java.util.Scanner;

abstract class PaymentMethod{
    abstract void pay(double amount);
}

class CreditCardPayment extends PaymentMethod{
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}
class DebitCardPayment extends PaymentMethod{
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Debit Card.");
    }
}
class UPIPayment extends PaymentMethod{
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}

public class LearnJava {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the payment amount");
        double am1 = sc.nextDouble();
        System.out.println("Enter 1 for Credit Card, 2 for Debit Card, 3 for UPI");
        int choice = sc.nextInt();
        if(choice == 1){
            PaymentMethod p1 = new CreditCardPayment();
            p1.pay(am1);
        } else if(choice == 2){
            PaymentMethod p2 = new DebitCardPayment();
            p2.pay(am1);
        } else if(choice == 3) {
            PaymentMethod p3 = new UPIPayment();
            p3.pay(am1);
        } else {
            System.out.println("Invalid choice");
        }
    }
}