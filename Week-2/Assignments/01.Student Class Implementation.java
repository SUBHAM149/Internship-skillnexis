
class Student {

    // Attributes
    int rollNo;
    String name;
    String course;

    // Method
    void displayStudentInfo() {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }

    public static void main(String[] args) {

        // Creating object
        Student s1 = new Student();

        // Assigning values
        s1.rollNo = 101;
        s1.name = "Subham Behera";
        s1.course = "Data Science";

        // Calling method
        s1.displayStudentInfo();
    }
}


OUTPUT
-----------
Roll Number: 101
Name: Subham Behera
Course: Data Science
