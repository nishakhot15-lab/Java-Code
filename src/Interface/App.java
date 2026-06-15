package Interface;
interface Payment {
    void pay(double amount);
}

// Credit Card Payment
class CreditCard implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Credit Card");
    }
}

// UPI Payment
class UPI implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

// Debit Card Payment
class DebitCard implements Payment {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Debit Card");
    }
}

public class App {

    public static void main(String[] args) {

        double amount = 1500;

        CreditCard c = new CreditCard();
        UPI u = new UPI();
        DebitCard d = new DebitCard();

        c.pay(amount);
        u.pay(amount);
        d.pay(amount);
    }
}