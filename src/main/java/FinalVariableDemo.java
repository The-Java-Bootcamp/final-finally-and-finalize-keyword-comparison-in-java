public class FinalVariableDemo {
    static class Student {
        final String name;

        Student(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        final int MAX_SIZE = 100;
        // MAX_SIZE = 200; // Compilation error — can't reassign a final primitive

        final StringBuilder builder = new StringBuilder("Hello");
        // builder = new StringBuilder("New"); // Compilation error — can't reassign the reference

        builder.append(" World"); // This is fine — mutating the object, not the reference
        System.out.println(builder.toString());

        Student student = new Student("Alice");
        System.out.println("Student: " + student.name);
    }
}