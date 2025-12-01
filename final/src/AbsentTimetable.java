import java.io.*;
import java.util.*;

public class AbsentTimetable {

    public void showAbsentMarks() {
        File file = new File("absentMarks.txt");
        if (!file.exists() || file.length() == 0) {
            System.out.println("No absent marks recorded yet.");
            return;
        }

        Map<String, List<String>> studentAbsentHistory = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String date = parts[0];
                    String student = parts[1];
                    String status = parts[2];
                    if (status.equalsIgnoreCase("Absent")) {
                        studentAbsentHistory.computeIfAbsent(student, k -> new ArrayList<>()).add(date);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading absent marks: " + e.getMessage());
            return;
        }

        System.out.println("== Absent Marks Timetable ==");
        for (Map.Entry<String, List<String>> entry : studentAbsentHistory.entrySet()) {
            System.out.println(entry.getKey() + ": " + String.join(", ", entry.getValue()));
        }
    }
}
