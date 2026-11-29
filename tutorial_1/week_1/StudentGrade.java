import java.util.Scanner;

public class StudentGrade {

    // Converts a numeric mark into a letter grade
    static String getGrade(double mark) {
        if (mark >= 85) return "A";
        if (mark >= 75) return "B+";
        if (mark >= 65) return "B";
        if (mark >= 55) return "C";
        if (mark >= 50) return "D";
        return "F";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Student name      : ");
        String name = sc.nextLine();

        System.out.print("Assignment mark   : ");
        double assignment = Double.parseDouble(sc.nextLine());
        System.out.print("Quiz mark         : ");
        double quiz = Double.parseDouble(sc.nextLine());
        System.out.print("Final exam mark   : ");
        double exam = Double.parseDouble(sc.nextLine());

        double average = (assignment + quiz + exam) / 3;
        String grade = getGrade(average);

        System.out.println("\n----- RESULT -----");
        System.out.println("Name    : " + name);
        System.out.printf("Average : %.2f%n", average);
        System.out.println("Grade   : " + grade);
        System.out.println("Status  : " + (grade.equals("F") ? "FAIL" : "PASS"));

        sc.close();
    }
}
