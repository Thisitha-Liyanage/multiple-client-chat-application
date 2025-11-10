import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class client2 {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("127.0.0.1" , 5555);
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        DataInputStream in = new DataInputStream(socket.getInputStream());
        Scanner scanner = new Scanner(System.in);

        while(true) {
            String command = scanner.nextLine();
            out.writeUTF(command);
            out.flush();
            System.out.println("server says : " + in.readUTF());
        }
    }
}
