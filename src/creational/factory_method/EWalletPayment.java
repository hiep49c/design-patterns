package creational.factory_method;

/**
 * Concrete Product - Thanh toán bằng ví điện tử
 *
 * Triển khai cụ thể logic thanh toán qua ví điện tử (MoMo, ZaloPay...),
 * bao gồm xác thực tài khoản, kiểm tra số dư và trừ tiền.
 */
public class EWalletPayment implements Payment {

    private final String walletId;

    public EWalletPayment(String walletId) {
        this.walletId = walletId;
    }

    @Override
    public void pay(double amount) {
        // Logic thanh toán qua ví: xác thực tài khoản -> kiểm tra số dư -> trừ tiền
        System.out.println("[Ví điện tử] Thanh toán " + amount + " VND từ ví " + walletId);
        System.out.println("  → Xác thực tài khoản ví... OK");
        System.out.println("  → Kiểm tra số dư... OK");
        System.out.println("  → Trừ tiền thành công!");
    }

    @Override
    public void refund(double amount) {
        System.out.println("[Ví điện tử] Hoàn " + amount + " VND về ví " + walletId);
    }

    @Override
    public String getPaymentMethod() {
        return "E-Wallet";
    }
}
