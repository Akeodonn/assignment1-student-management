// Driver program: creates students and a course, then processes the data.
public class Main {

    // Returns the student with the highest GPA.
    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && (top == null || arr[i].getGpa() > top.getGpa())) {
                top = arr[i];
            }
        }
        return top;
    }

    // Counts students with GPA >= 3.5.
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    // Sums credits of all students.
    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student[] students = new Student[5];
        students[0] = new Student("Aisha Kazymbek", "250001", "Big Data Analysis");
        students[1] = new Student("Nurali Kassymov", "250002", "Big Data Analysis");
        students[2] = new Student("Ayana Serik", "250003", "Software Engineering");
        students[3] = new Student("Dana Omar", "250004", "Cybersecurity");
        students[4] = new Student("Timur Bek", "250005", "Data Science");

        // Set GPAs
        students[0].updateGPA(3.8);
        students[1].updateGPA(3.4);
        students[2].updateGPA(3.9);
        students[3].updateGPA(3.1);
        students[4].updateGPA(3.6);

        // Add credits
        students[0].addCredits(60);
        students[1].addCredits(45);
        students[2].addCredits(72);
        students[3].addCredits(30);
        students[4].addCredits(54);

        // Invalid data to demonstrate error handling
        students[3].updateGPA(5.0);
        students[2].addCredits(-5);

        System.out.println("=== Students ===");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        // Create a course and insert students
        Course course = new Course("Object-Oriented Programming", "Dr. Ivanov", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(students[0], 10);

        System.out.println();
        System.out.println("=== Course ===");
        System.out.println(course);
        System.out.println("Highest credit student: " + course.highestCreditStudent().getName());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

        System.out.println();
        System.out.println("=== Array processing ===");
        System.out.println("Top student: " + getTopStudent(students).getName());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}