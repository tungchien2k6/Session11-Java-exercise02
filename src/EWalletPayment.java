public class EWalletPayment extends Payment implements Refundable {
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng VÍ ĐIỆN TỬ: " + amount + " VND");
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền vào VÍ ĐIỆN TỬ: " + amount + " VND");
    }
}