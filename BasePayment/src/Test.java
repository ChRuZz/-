// 测试代码：统一计算支付金额（预期所有支付类型返回正向金额）
public class Test {
    // 方法：接收任意BasePayment子类，计算并打印支付金额
    public static void printPayAmount(BasePayment payment, double amount) {
        double result = payment.calculatePayAmount(amount);
        System.out.println("实际支付金额：" + result);
        // 业务逻辑：后续可能基于“正向金额”处理（如记账、对账）
    }

    public static void main(String[] args) {
        // 正常场景：基础支付、优惠券支付（符合预期）
        printPayAmount(new BasePayment(), 100); // 实际支付金额：100.0
        printPayAmount(new CouponPayment(20), 100); // 实际支付金额：80.0

        // 错误场景：退款支付替换父类，返回负数，破坏业务逻辑
        printPayAmount(new RefundPayment(), 100); // 实际支付金额：-100.0（与预期正向金额矛盾）
    }
}