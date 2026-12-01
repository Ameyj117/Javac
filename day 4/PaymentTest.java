class Payment {
    void pay(double amount) {
        System.out.println("Generic payment: " + amount);
    }
}
class CardPayment extends Payment {
    @Override   
    void pay(double amount) {
        System.out.println("Paid by card payment: " + amount);
    }
}
class UpiPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid by UPI payment: " + amount);
    }
}
public class PaymentTest {
    public static void main(String[] args) {
       Payment payment;
       payment=new CardPayment();
       payment.pay(1000);
       payment=new UpiPayment();
       payment.pay(2000);
    }
}