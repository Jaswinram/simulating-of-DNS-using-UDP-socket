import java.io.*;
import java.net.*;

public class UDPServer {
    // Utility function to find index of host in array
    private static int indexOf(String[] array, String str) {
        str = str.trim();
        for (int i = 0; i < array.length; i++) {
            if (array[i].equalsIgnoreCase(str))  // case-insensitive check
                return i;
        }
        return -1;
    }

    public static void main(String[] args) throws IOException {
        String[] hosts = { "zoho.com", "gmail.com", "google.com", "facebook.com" };
        String[] ip = { "172.28.251.59", "172.217.11.5", "172.217.11.14", "31.13.71.36" };

        DatagramSocket serverSocket = new DatagramSocket(1362); // create once
        byte[] sendData = new byte[1024];
        byte[] receiveData = new byte[1024];

        System.out.println("DNS Server started on port 1362...");
        System.out.println("Press Ctrl + C to Quit");

        while (true) {
            try {
                // Receive packet
                DatagramPacket recvPack = new DatagramPacket(receiveData, receiveData.length);
                serverSocket.receive(recvPack);

                String request = new String(recvPack.getData(), 0, recvPack.getLength()).trim();
                InetAddress clientAddress = recvPack.getAddress();
                int clientPort = recvPack.getPort();

                System.out.println("Request for host: " + request);

                // Find IP for the host
                String reply;
                int index = indexOf(hosts, request);
                if (index != -1) {
                    reply = ip[index];
                } else {
                    reply = "Host Not Found";
                }

                // Send response
                sendData = reply.getBytes();
                DatagramPacket sendPack = new DatagramPacket(sendData, sendData.length, clientAddress, clientPort);
                serverSocket.send(sendPack);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        // serverSocket.close();  // never reached unless you add shutdown logic
    }
}
