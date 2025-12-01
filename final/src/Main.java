import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        Timetable timetableService = new Timetable();
        GradeDivination gradeDivisionService = new GradeDivination();
        Marks marksService = new Marks();
        AbsentMarks absentMarksService = new AbsentMarks();      // 4-cü funksiya
        AttendanceSheet attendanceSheetService = new AttendanceSheet(); // 5-ci funksiya
        ChangePassword changePasswordService = new ChangePassword();    // 6-cı funksiya

        while (running) {
            System.out.println("== Main Page ==");
            System.out.println("1. Lesson Timetable");
            System.out.println("2. Grade Division");
            System.out.println("3. Enter Marks");
            System.out.println("4. Put Absent Marks");
            System.out.println("5. Absent Marks Timetable");
            System.out.println("6. Change Password");
            System.out.println("7. Exit");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    timetableService.showTimetable();
                    break;
                case 2:
                    gradeDivisionService.showGradeDivination();
                    break;
                case 3:
                    marksService.showMarks();
                    break;
                case 4:
                    absentMarksService.showAbsentMarks();
                    break;
                case 5:
                    attendanceSheetService.showAttendanceSheet();
                    break;
                case 6:
                    changePasswordService.changePassword();
                    break;
                case 7:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
