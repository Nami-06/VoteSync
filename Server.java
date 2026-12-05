import java.io.*;
import java.net.*;

// VoteSync SERVER: checks voter details in voters.txt and records votes
public class Server {
    static final int PORT = 5003;   // same port must be used in Client.java

    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(PORT);          // create + bind + listen
        System.out.println("SERVER waiting for the CLIENT....");

        while (true) {
            Socket client = server.accept();                   // connection established
            System.out.println("Client connected");

            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);

            // 1. Receive registration ID and age from client
            String id = in.readLine();
            String ageText = in.readLine();

            // 2. Check the voter in voters.txt (format: id,name,age)
            String[] voter = findVoter(id);                    // {name, age} or null

            int age = -1;
            try {
                age = Integer.parseInt(ageText.trim());
            } catch (NumberFormatException e) {
                // age stays -1 (not a number)
            }

            if (age < 0) {
                out.println("NOT ELIGIBLE: Age must be a number.");
            } else if (voter == null) {
                out.println("NOT ELIGIBLE: Registration ID " + id + " not found in the register.");
            } else if (age != Integer.parseInt(voter[1])) {
                out.println("NOT ELIGIBLE: Age does not match the register for ID " + id + ".");
            } else if (age < 18) {
                out.println("NOT ELIGIBLE: " + voter[0] + ", you must be 18 or above to vote.");
            } else if (alreadyVoted(id)) {
                out.println("NOT ELIGIBLE: " + voter[0] + ", you have already voted.");
            } else {
                out.println("ELIGIBLE: Welcome " + voter[0] + "! You can vote.");

                // 3. Receive the vote and save it in votes.txt
                String candidate = in.readLine();
                FileWriter fw = new FileWriter("votes.txt", true);
                fw.write(id + "," + candidate + "\n");
                fw.close();
                out.println("Vote recorded for " + candidate + ". Thank you!");
                System.out.println("Vote recorded: " + id + " -> " + candidate);
            }

            client.close();
        }
    }

    // Look for the registration ID in voters.txt, return {name, age} or null
    static String[] findVoter(String id) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("voters.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            String[] p = line.split(",");
            if (p[0].trim().equals(id.trim())) {
                br.close();
                return new String[] { p[1].trim(), p[2].trim() };
            }
        }
        br.close();
        return null;
    }

    // Check votes.txt to see if this ID has already voted
    static boolean alreadyVoted(String id) throws IOException {
        File f = new File("votes.txt");
        if (!f.exists()) return false;
        BufferedReader br = new BufferedReader(new FileReader(f));
        String line;
        while ((line = br.readLine()) != null) {
            if (line.split(",")[0].trim().equals(id.trim())) {
                br.close();
                return true;
            }
        }
        br.close();
        return false;
    }
}
