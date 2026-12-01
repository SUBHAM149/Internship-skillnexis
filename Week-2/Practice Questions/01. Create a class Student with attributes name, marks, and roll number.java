
public class Student {

    // Attributes
    String name;
    int marks;
    int rollNumber;

    // Method to display student details
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Roll Number: " + rollNumber);
    }

    public static void main(String[] args) {

        // Creating object
        Student s1 = new Student();

        // Assigning values
        s1.name = "Subham";
        s1.marks = 85;
        s1.rollNumber = 101;

        // Calling method
        s1.displayDetails();
    }
}

Output:
------------------
Student Name: Subham
Marks: 85
Roll Number: 101
