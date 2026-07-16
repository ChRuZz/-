package transport;

import java.util.Random;

public class ConnectionContext {

    // 当前TCP状态
    public TCPState state;

    // 初始序列号
    public int initialSeq;

    // 当前发送序列号
    public int sendBase;

    // 当前接收序列号
    public int recvBase;

    // 固定窗口大小
    public int windowSize = 3072;

    // 接收窗口大小
    public int recvWindow = 3072;

    // 下一个待发送序列号
    public int nextSeqNum;

    // 拥塞窗口
    public int congestionWindow = 3072;

    public ConnectionContext() {

        // 初始状态
        state = TCPState.CLOSED;
    }

    // 生成随机序列号
    public void generateInitialSeq() {

        Random random = new Random();

        initialSeq = random.nextInt(256);

        sendBase = initialSeq;
    }
}