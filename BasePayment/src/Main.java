// 父类：基础支付（约定：支持正向支付，金额为正数）
class BasePayment {
    // 计算支付金额：orderAmount为订单金额，返回实际支付金额（正数）
    public double calculatePayAmount(double orderAmount) {
        if (orderAmount <= 0) {
            throw new IllegalArgumentException("订单金额必须大于0");
        }
        return orderAmount; // 无优惠，直接返回订单金额
    }
}
