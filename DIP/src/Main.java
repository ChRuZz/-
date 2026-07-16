// 1. 抽象层：定义推送行为的接口（抽象）
interface MessagePusher {
    void push(String message);
}

// 2. 低层模块：APP推送实现（依赖抽象）
class AppPush implements MessagePusher {
    @Override
    public void push(String message) {
        System.out.println("APP内推送消息：" + message);
    }
}

// 2. 低层模块：新增短信推送实现（依赖抽象）
class SmsPush implements MessagePusher {
    @Override
    public void push(String message) {
        System.out.println("短信推送消息：" + message);
    }
}

// 3. 高层模块：消息通知服务（依赖抽象）
class NotificationService {
    // 依赖抽象接口，而非具体实现
    private MessagePusher pusher;

    // 通过构造函数注入依赖（依赖注入）
    public NotificationService(MessagePusher pusher) {
        this.pusher = pusher;
    }

    // 业务逻辑与具体推送方式解耦
    public void sendNotification(String userId, String content) {
        System.out.println("准备向用户[" + userId + "]发送通知");
        pusher.push(content); // 调用抽象方法，不关心具体实现
    }
}

// 测试类
public class Main {
    public static void main(String[] args) {
        // 使用APP推送（无需修改NotificationService）
        NotificationService appService = new NotificationService(new AppPush());
        appService.sendNotification("10086", "您有新的消息待查看");
        // 输出：
        // 准备向用户[10086]发送通知
        // APP内推送消息：您有新的消息待查看

        // 切换为短信推送（仅新增实现类，无需修改核心服务）
        NotificationService smsService = new NotificationService(new SmsPush());
        smsService.sendNotification("10010", "您的套餐已到期");
        // 输出：
        // 准备向用户[10010]发送通知
        // 短信推送消息：您的套餐已到期
    }
}
