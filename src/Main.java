public class Main {
    public static void main(String[] args) {
        // creating 5 students
        Student s1 = new Student("Ayaulym", "262307", "Data Science");
        Student s2 = new Student("Aiym", "262310", "Software Engineering");
        Student s3 = new Student("Liliya", "262304", "Cybersecurity");
        Student s4 = new Student("Ayagul", "262367", "Data Science");
        Student s5 = new Student("Aruzhan", "262301", "Information Systems");

        // updating gpa and credits
        s1.updateGPA(3.92);
        s1.addCredits(45);

        s2.updateGPA(3.33);
        s2.addCredits(60);

        s3.updateGPA(3.85);
        s3.addCredits(30);

        s4.updateGPA(3.45);
        s4.addCredits(75);

        s5.updateGPA(2.5);
        s5.addCredits(50);

        //printing all students
        System.out.println("ALL STUDENTS");
        Student[] students = {s1, s2, s3, s4, s5};
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        //testing Course class
        System.out.println();
        System.out.println("COURSE INFORMATION");
        Course oop = new Course("Object-Oriented Programming", "Aidynkyzy Aidana", 6);
        oop.addStudent(s1, 0);
        oop.addStudent(s2, 1);
        oop.addStudent(s3, 2);
        oop.addStudent(s4, 3);
        oop.addStudent(s5, 4);

        System.out.println(oop);
        System.out.println("Average GPA: " + oop.courseAverageGPA());

        Student maxCreds = oop.highestCreditStudent();
        if (maxCreds != null) {
            System.out.println("Student with highest credits: " + maxCreds.getName() + " (" + maxCreds.getCredits() + ")");
        }

        //array tasks
        System.out.println();
        System.out.println("STATISTICS");
        Student topStudent = getTopStudent(students);
        if (topStudent != null) {
            System.out.println("Top GPA student: " + topStudent.getName() + " (" + topStudent.getGpa() + ")");
        }
        System.out.println("Honors students count: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student best = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (best == null || arr[i].getGpa() > best.getGpa()) {
                    best = arr[i];
                }
            }
        }
        return best;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                sum += arr[i].getCredits();
            }
        }
        return sum;
    }
}