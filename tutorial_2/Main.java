public class Main {

    public static void main(String[] args) {

        // One array of Person references holding different object types
        Person[] people = {
            new Person("Siti", "P2001"),
            new Student("Islam Kamrul", "202509010044"),
            new Lecturer("Sir Nazmirul", "L3001")
        };

        for (Person p : people) {
            p.introduce();   // the correct version runs at runtime
        }
    }
}
