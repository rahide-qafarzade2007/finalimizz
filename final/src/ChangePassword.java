import java.io.*;
import java.util.*;

public class ChangePassword {

    private Scanner sc = new Scanner(System.in);

    public void changePassword() {
        String userFile = "teacher.txt"; // müəllimin istifadəçi faylı

        List<String> lines = new ArrayList<>();

        // Faylı oxu
        try (BufferedReader br = new BufferedReader(new FileReader(userFile))) {
            String line;
            while ((line = br.readLine()) != null) lines.add(line);
        } catch (IOException e) {
            System.out.println("Error reading teacher file: " + e.getMessage());
            return;
        }

        // Parolu dəyişmək
        System.out.print("Enter current password: ");
        String current = sc.nextLine();

        if (lines.isEmpty() || !lines.get(0).equals(current)) {
            System.out.println("Incorrect current password!");
            return;
        }

        System.out.print("Enter new password: ");
        String newPass = sc.nextLine();

        lines.set(0, newPass); // faylda parolu dəyişdir

        // Fayla yaz
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(userFile)))) {
            for (String l : lines) pw.println(l);
        } catch (IOException e) {
            System.out.println("Error updating password: " + e.getMessage());
            return;
        }

        System.out.println("Password changed successfully!");
    }
}
