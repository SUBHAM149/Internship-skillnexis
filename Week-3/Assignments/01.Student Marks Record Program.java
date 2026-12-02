Store data in an ArrayList and calculate highest & lowest marks
----------------------------------------------------------------

import java.util.ArrayList;
import java.util.Scanner;

public class StudentMarksRecord {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marks = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Store student marks
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks.add(sc.nextInt());
        }

        // Initialize highest and lowest marks
        int highest = marks.get(0);
        int lowest = marks.get(0);

        // Calculate highest and lowest marks
        for (int mark : marks) {
            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        System.out.println("\nStudent Marks: " + marks);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        sc.close();
    }
}

Output
-------------
Enter number of students: 5
Enter marks of student 1: 85
Enter marks of student 2: 92
Enter marks of student 3: 76
Enter marks of student 4: 88
Enter marks of student 5: 65

Student Marks: [85, 92, 76, 88, 65]
Highest Marks: 92
Lowest Marks: 65
