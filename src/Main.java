public class Main {
    public static void main(String[] args) {
        Payment[] payments = {
                new CashPayment(500000),
                new CreditCardPayment(1200000),
                new EWalletPayment(850000)
        };

        System.out.println("=== DANH SÁCH THANH TOÁN ===\n");

        for (Payment p : payments) {
            p.printAmount();
            p.pay();

            if (p instanceof Refundable) {
                Refundable refundable = (Refundable) p;
                refundable.refund();
            }

            System.out.println("-----------------------------------");
        }
    }
}