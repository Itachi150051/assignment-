//encapsulation is bunddling or wrapping data and valubles into a single unit, known as a classes.

public class StudentMain {
    public static void main(String[] args) {
        Student s = new Student("Aline", 20, 14.5);
        System.out.println(s.getName() + ", " + s.getAge() + ", " + s.getGrade()
                + ", passing = " + s.isPassing());

        // Valid change
        s.setGrade(8);
        System.out.println("Grade changed to " + s.getGrade() + ", passing = " + s.isPassing());

        // Invalid changes: each should be rejected and the old value kept
        try {
            s.setAge(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage() + " (age still " + s.getAge() + ")");
        }

        try {
            s.setGrade(25);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage() + " (grade still " + s.getGrade() + ")");
        }

        try {
            s.setName("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage() + " (name still " + s.getName() + ")");
        }
    }
}
