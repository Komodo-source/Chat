import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;



public class transmitter {
    
    public boolean sendBlock(String message, InetAddress ipAddress) throws IOException{
        //TODO: implémenter try except pour return false  
        //Create socket obj
        System.out.println("Sending Block: " + message);
        System.out.println("to: " + ipAddress);

        DatagramSocket ds = new DatagramSocket();
        InetAddress ip = ipAddress;
        byte buf[] = null;

        //convert string to byte array
        buf = message.getBytes();
        
        // Create the datagramPacket for sending
        // the data.
        DatagramPacket DpSend =
            new DatagramPacket(buf, buf.length, ip, 5012);

        ds.send(DpSend);
        System.out.println("Block sent successfully.");
        return true;
    }

    public boolean receiveBLock() throws IOException {  
        // cette fonction n'implémente pas de booucle infinie
        // Elle sera appelé directement par le js qui l'implémentera en librairie
        //c'est lui qui va run la boucle infinie

        System.out.println("Waiting for a block...");
        DatagramSocket ds = new DatagramSocket(5012);
        byte[] receive = new byte[65535];

        DatagramPacket DpReceive = null;

        DpReceive = new DatagramPacket(receive, receive.length);
        ds.receive(DpReceive);

        // Clear the buffer after every message.
        receive = new byte[65535];
        return true;
    }

    // A utility method to convert the byte array
    // data into a string representation.
    public static StringBuilder data(byte[] a)
    {
        if (a == null)
            return null;
        StringBuilder ret = new StringBuilder();
        int i = 0;
        while (a[i] != 0)
        {
            ret.append((char) a[i]);
            i++;
        }
        return ret;
    }
}