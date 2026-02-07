
public class Main {
    public static void main(String[] args) {

        // Create Student object
        Student student = new Student();

        // Set student details
        student.setDetails("Ana Cruz", 20, 85.5);

        // Call methods
        System.out.println("Student Name: " + student.getName());
        System.out.println();

        student.displayInfo();
    }
}
