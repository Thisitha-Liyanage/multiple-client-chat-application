import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    // Shared list of all client output streams
    private static final List<DataOutputStream> clientOutputs = Collections.synchronizedList(new ArrayList<>());

    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(5555);
        System.out.println("Server started");

        while (true) {
            Socket socket = serverSocket.accept();
            System.out.println("Client connected");

            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            clientOutputs.add(out); 

            new Thread(() -> {
                try {
                    handleClient(socket, out);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }

    public static void handleClient(Socket socket, DataOutputStream out) throws IOException {
        DataInputStream in = new DataInputStream(socket.getInputStream());

        while (true) {
            String clientMessage = in.readUTF();
            System.out.println("Client says: " + clientMessage);

            // Server operator inputs reply
            System.out.print("Reply to all clients: ");
            String reply = new Scanner(System.in).nextLine();

            // Broadcast reply to all clients
            synchronized (clientOutputs) {
                for (DataOutputStream dos : clientOutputs) {
                    dos.writeUTF(reply);
                    dos.flush();
                }
            }
        }
    }
}
