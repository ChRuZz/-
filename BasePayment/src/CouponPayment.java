// 子类1：优惠券支付（遵循父类约定，正确扩展）
class CouponPayment extends BasePayment {
    private double couponAmount; // 优惠券金额

    public CouponPayment(double couponAmount) {
        this.couponAmount = couponAmount;
    }

    @Override
    public double calculatePayAmount(double orderAmount) {
        super.calculatePayAmount(orderAmount); // 复用父类参数校验
        double actualAmount = orderAmount - couponAmount;
        return Math.max(actualAmount, 0); // 最低支付0元
    }
}
