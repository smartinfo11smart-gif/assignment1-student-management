public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }

    // getters
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    //setters
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setId(String id) {
        if (id != null && !id.isEmpty()) {
            this.id = id;
        }
    }

    public void setMajor(String major) {
        if (major != null && !major.isEmpty()) {
            this.major = major;
        }
    }

    //for checking gpa
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA value");
        }
    }

    //for checking credits
    public void setCredits(int credits) {
        if (credits >= 0) {
            this.credits = credits;
        } else {
            System.out.println("Credits cannot be negative");
        }
    }

    //sum credits
    public void addCredits(int c) {
        if (c > 0) {
            this.credits += c;
        } else {
            System.out.println("Credits must be greater than 0");
        }
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    //checking honor of students
    public boolean isHonors() {
        return gpa >= 3.5;
    }

    //final text
    public String toString() {
        return "Student: " + name + " ID: " + id + " Major: " + major +
                ", GPA: " + gpa + ", Credits: " + credits;
    }
}