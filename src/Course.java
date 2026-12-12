// Represents a course that contains an array of students (composition).
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    // Creates a course with a fixed number of places for students.
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size < 1) {
            size = 1;
        }
        this.students = new Student[size];
    }

    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }

    // Puts a student into the array at the given index (with validation).
    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Student is null");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Invalid index: " + index);
            return;
        }
        students[index] = s;
    }

    // Calculates the average GPA of all enrolled students.
    public double courseAverageGPA() {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    // Finds the student with the most credits.
    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null
                    && (best == null || students[i].getCredits() > best.getCredits())) {
                best = students[i];
            }
        }
        return best;
    }

    // Returns a short summary of the course.
    @Override
    public String toString() {
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }
        return "Course{name='" + courseName + "', instructor='" + instructor
                + "', enrolled=" + count + "/" + students.length + "}";
    }
}