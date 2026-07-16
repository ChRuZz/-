// 子类2：退款支付（错误继承，破坏父类约定）
class RefundPayment extends BasePayment {
    // 退款：实际金额为负数（反向支付），但父类约定“金额为正数”
    @Override
    public double calculatePayAmount(double orderAmount) {
        int num = (int) orderAmount;
        if (orderAmount <= 0) {
            throw new IllegalArgumentException("退款金额必须大于0");
        }
        return num; // 返回负数，破坏父类“正向支付”约定
    }
}