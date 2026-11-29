public class Main {
    public static void main(String[] args) {
        Employee staff = new Employee("E200", "Puan Aisyah");
        Lecturer lecturer = new Lecturer("L100", "Dr Ahmad", "Java Programming",
                "Faculty of Information Technology");

        lecturer.displayInfo();

        System.out.println("\n(Non-teaching employee)");
        staff.displayInfo();
    }
}
