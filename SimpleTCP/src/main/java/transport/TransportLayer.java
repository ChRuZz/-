package transport;

public class TransportLayer {

    // 连接上下文
    private ConnectionContext ctx;

    // 名字
    private String name;

    public TransportLayer(String name) {

        this.name = name;

        ctx = new ConnectionContext();
    }

    // 主动建立连接
    public void activeOpen(TransportLayer server) {

        System.out.println(name +
                ": 开始建立连接");

        ctx.generateInitialSeq();

        STCPPacket synPacket =
                new STCPPacket();

        synPacket.SYN = true;

        synPacket.seq =
                ctx.sendBase;

        ctx.state =
                TCPState.SYN_SENT;

        System.out.println(name +
                ": 发送 SYN");

        server.receivePacket(
                synPacket,
                this);
    }

    // 收包
    public void receivePacket(STCPPacket packet,
                              TransportLayer sender) {

        // SYN
        if (packet.SYN && !packet.ACK) {

            System.out.println(name + ": 收到 SYN");

            ctx.generateInitialSeq();

            STCPPacket synAck = new STCPPacket();
            synAck.SYN = true;
            synAck.ACK = true;
            synAck.seq = ctx.sendBase;
            synAck.ack = packet.seq + 1;

            ctx.state = TCPState.SYN_RECEIVED;

            System.out.println(name + ": 回复 SYN+ACK");

            sender.receivePacket(synAck, this);
        }

        // SYN+ACK
        else if (packet.SYN && packet.ACK) {

            System.out.println(name + ": 收到 SYN+ACK");

            STCPPacket ack = new STCPPacket();
            ack.ACK = true;
            ack.seq = ctx.sendBase;
            ack.ack = packet.seq + 1;

            ctx.state = TCPState.ESTABLISHED;

            System.out.println(name + ": 回复 ACK");

            sender.receivePacket(ack, this);
        }

        // DATA
        else if (packet.hasData()) {

            String data = new String(packet.payload);

            System.out.println(name + ": 收到数据 -> " + data);

            ctx.recvBase = packet.seq + packet.payload.length;

            STCPPacket ack = new STCPPacket();
            ack.ACK = true;
            ack.ack = ctx.recvBase;

            System.out.println(name + ": 回复ACK -> " + ack.ack);

            sender.receivePacket(ack, this);
        }

        // FIN
        else if (packet.FIN) {

            System.out.println(name + ": 收到 FIN");

            STCPPacket ack = new STCPPacket();
            ack.ACK = true;
            ack.ack = packet.seq + 1;

            System.out.println(name + ": 回复 FIN ACK");

            sender.receivePacket(ack, this);

            if (ctx.state == TCPState.ESTABLISHED) {

                ctx.state = TCPState.CLOSE_WAIT;

                STCPPacket fin = new STCPPacket();
                fin.FIN = true;

                System.out.println(name + ": 发送 FIN");

                sender.receivePacket(fin, this);

                ctx.state = TCPState.LAST_ACK;
            }

            else if (ctx.state == TCPState.FIN_WAIT_2) {
                ctx.state = TCPState.CLOSED;
                System.out.println(name + ": 连接关闭");
            }
        }

        // ACK
        else if (packet.ACK) {

            if (ctx.state == TCPState.SYN_RECEIVED) {

                ctx.state = TCPState.ESTABLISHED;

                System.out.println(name + ": 连接建立成功");
            }

            else if (ctx.state == TCPState.FIN_WAIT_1) {

                ctx.state = TCPState.FIN_WAIT_2;
                System.out.println(name + ": 收到 FIN ACK");
            }

            else if (ctx.state == TCPState.LAST_ACK) {

                ctx.state = TCPState.CLOSED;
                System.out.println(name + ": 连接关闭");
            }

            else {

                // 只处理真正的数据ACK（避免FIN干扰）
                if (ctx.state != TCPState.FIN_WAIT_1
                        && ctx.state != TCPState.LAST_ACK) {

                    System.out.println(name + ": 收到数据ACK -> " + packet.ack);

                    ctx.sendBase = packet.ack;

                    System.out.println(name + ": 窗口滑动到 -> " + ctx.sendBase);

                } else {

                    // FIN阶段ACK只做日志，不滑动窗口
                    System.out.println(name + ": 收到控制ACK -> " + packet.ack);
                }
            }
        }
    }

    // 发送数据
    public void send(String data,
                     TransportLayer receiver) {


        if (ctx.state !=
                TCPState.ESTABLISHED) {

            System.out.println(name +
                    ": 连接未建立");

            return;
        }

        STCPPacket packet =
                new STCPPacket();

        packet.seq =
                ctx.nextSeqNum;

        packet.payload =
                data.getBytes();
        // 已发送但未确认的数据量
        int unAcked =
                ctx.nextSeqNum
                        - ctx.sendBase;

        // 当前发送窗口
        int sendWindow =
                Math.min(
                        ctx.recvWindow,
                        ctx.congestionWindow
                );

        // 检查窗口是否已满
        if (unAcked +
                packet.payload.length
                > sendWindow) {

            System.out.println(name +
                    ": 发送窗口已满");

            return;
        }
        // 检查窗口大小
        int windowSize =
                Math.min(
                        ctx.recvWindow,
                        ctx.congestionWindow
                );

        // 超出窗口
        if (packet.payload.length >
                windowSize) {

            System.out.println(name +
                    ": 数据超过窗口大小");

            return;
        }

        System.out.println(name +
                ": 发送数据 -> "
                + data);

        ctx.nextSeqNum +=
                packet.payload.length;

        receiver.receivePacket(
                packet,
                this);
    }

    // 关闭连接
    public void close(TransportLayer receiver) {

        if (ctx.state !=
                TCPState.ESTABLISHED) {

            System.out.println(name +
                    ": 当前不能关闭");

            return;
        }

        STCPPacket finPacket =
                new STCPPacket();

        finPacket.FIN = true;

        finPacket.seq =
                ctx.sendBase;

        ctx.state =
                TCPState.FIN_WAIT_1;

        System.out.println(name +
                ": 发送 FIN");

        receiver.receivePacket(
                finPacket,
                this);
    }

    // 打印状态
    public void printState() {

        System.out.println(name +
                " 当前状态: "
                + ctx.state);
    }
}