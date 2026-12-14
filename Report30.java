public class InterfacePaymentDemo {
    public static void main(String[] args) {
        PaymentMethod card = new CreditCard();
        PaymentMethod mobile = new MobileBanking();

        card.makePayment(2500);
        mobile.makePayment(1200);
    }
}

interface PaymentMethod {
    void makePayment(double amount);
}

class CreditCard implements PaymentMethod {
    @Override
    public void makePayment(double amount) {
        System.out.println("Paid " + amount + " BDT using Credit Card.");
    }
}

class MobileBanking implements PaymentMethod {
    @Override
    public void makePayment(double amount) {
        System.out.println("Paid " + amount + " BDT using Mobile Banking.");
    }
}
