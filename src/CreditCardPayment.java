public class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng THẺ TÍN DỤNG: " + amount + " VND");
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền vào THẺ TÍN DỤNG: " + amount + " VND");
    }
}