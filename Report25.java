class Payment {
    void pay(double amount) {
        System.out.println("Processing generic payment of " + amount);
    }
}

class BkashPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " BDT via bKash.");
    }
}

class CardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " BDT via Credit/Debit Card.");
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        Payment p1 = new BkashPayment();
        Payment p2 = new CardPayment();

        p1.pay(1500);
        p2.pay(3200);
    }
}
