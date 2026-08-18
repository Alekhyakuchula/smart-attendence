import java.util.Scanner;

public class SmartAttendance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] students = {"Dharani", "Rahul", "Priya", "Kiran", "Anil"};
        boolean[] attendance = new boolean[students.length];

        System.out.println("===== SMART ATTENDANCE SYSTEM =====");

        for (int i = 0; i < students.length; i++) {
            System.out.print("Is " + students[i] + " present? (Y/N): ");
            char choice = sc.next().charAt(0);

            if (choice == 'Y' || choice == 'y') {
                attendance[i] = true;
            }
        }

        System.out.println("\n===== ATTENDANCE REPORT =====");

        int present = 0;

        for (int i = 0; i < students.length; i++) {
            if (attendance[i]) {
                System.out.println(students[i] + " - Present");
                present++;
            } else {
                System.out.println(students[i] + " - Absent");
            }
        }

        double percentage = (present * 100.0) / students.length;

        System.out.println("\nTotal Students : " + students.length);
        System.out.println("Present        : " + present);
        System.out.println("Absent         : " + (students.length - present));
        System.out.println("Attendance %   : " + percentage + "%");

        sc.close();
    }
}
