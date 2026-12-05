import java.io.*;
import java.net.*;
import java.util.Scanner;

// VoteSync CLIENT: sends voter details to the server and shows the result
public class Client {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("client online");

        Socket socket = new Socket("127.0.0.1", 5003);         // same port as Server.java
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        System.out.print("Enter Registration ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Age: ");
        String age = sc.nextLine();

        out.println(id);                                       // send to server
        out.println(age);

        String reply = in.readLine();                          // server's answer
        System.out.println(reply);

        if (reply.startsWith("ELIGIBLE")) {
            System.out.println("Candidates: 1. Alpha   2. Beta   3. Gamma");
            System.out.print("Enter candidate name: ");
            out.println(sc.nextLine());
            System.out.println(in.readLine());
        }

        socket.close();
    }
}
