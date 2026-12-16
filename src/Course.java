public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size > 0) {
            this.students = new Student[size];
        } else {
            this.students = new Student[5];
        }
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public Student[] getStudents() {
        return students;
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Student is null");
            return;
        }
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Index out of bounds: " + index);
        }
    }

    public double courseAverageGPA() {
        double sum = 0.0;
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

    public Student highestCreditStudent() {
        Student maxStudent = null;

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (maxStudent == null || students[i].getCredits() > maxStudent.getCredits()) {
                    maxStudent = students[i];
                }
            }
        }
        return maxStudent;
    }

    //final text
    public String toString() {
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                count++;
            }
        }
        return "Course: " + courseName + " | Instructor: " + instructor +
                " | Students enrolled: " + count + "/" + students.length;
    }
}