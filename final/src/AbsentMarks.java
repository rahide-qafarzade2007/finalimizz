import java.io.*;
import java.util.*;

public class AbsentMarks {

    private Scanner sc = new Scanner(System.in);

    public void putAbsentMarks() {
        List<String> students = readStudents("students.txt");

        // Tarixi daxil et
        System.out.print("Enter date (yyyy-mm-dd): ");
        String date = sc.nextLine();

        Map<String, String> absentMap = new HashMap<>();

        // Hər tələbə üçün absent/gəlmiş
        for (String student : students) {
            System.out.print("Is " + student + " absent? (y/n): ");
            String ans = sc.nextLine();
            absentMap.put(student, ans.equalsIgnoreCase("y") ? "Absent" : "Present");
        }

        // Fayla yaz
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter("absentMarks.txt", true)))) {
            for (Map.Entry<String, String> entry : absentMap.entrySet()) {
                pw.println(date + "," + entry.getKey() + "," + entry.getValue());
            }
        } catch (IOException e) {
            System.out.println("Error writing absent marks: " + e.getMessage());
        }

        System.out.println("Absent marks recorded for " + date + "!");
    }

    private List<String> readStudents(String fileName) {
        List<String> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) students.add(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Error reading students: " + e.getMessage());
        }
        return students;
    }
}
