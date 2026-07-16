package transport;

public class STCPPacket {

    public int seq;

    public int ack;

    public boolean SYN;

    public boolean ACK;

    public boolean FIN;

    public int window;

    public byte[] payload;

    // 是否有数据
    public boolean hasData() {

        return payload != null
                && payload.length > 0;
    }
}