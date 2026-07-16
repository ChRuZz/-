package transport;

public enum TCPState {

    CLOSED,

    LISTEN,

    SYN_SENT,

    SYN_RECEIVED,

    ESTABLISHED,

    FIN_WAIT_1,

    FIN_WAIT_2,

    CLOSE_WAIT,

    LAST_ACK,

    TIME_WAIT
}