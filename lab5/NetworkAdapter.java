package lab5;

import java.net.Socket;

class SocketTransmitter {

    public void sendPackage(byte[] data, int flags, boolean block) {
        System.out.println("Sending packet " + data.length + " " + flags + " " + block);
    }

}

interface MessageSender {
    void send(String message);
}

class TcpAdapter implements MessageSender {

    private final SocketTransmitter transmitter;

    public TcpAdapter(SocketTransmitter transmitter) {
        this.transmitter = transmitter;
    }

    @Override
    public void send(String message) {
        this.transmitter.sendPackage(message.getBytes(), 0x11 | 0x4, false);
    }

}

class UdpAdapter implements MessageSender {

    private final SocketTransmitter transmitter;

    public UdpAdapter(SocketTransmitter transmitter) {
        this.transmitter = transmitter;
    }

    @Override
    public void send(String message) {
        this.transmitter.sendPackage(message.getBytes(), 0x4 | 0x1, true);
    }

}

public class NetworkAdapter {

    public static void main(String[] args) {
        SocketTransmitter transmitter = new SocketTransmitter();

        UdpAdapter udpAdapter = new UdpAdapter(transmitter);

        udpAdapter.send("Hello World");
    }

}