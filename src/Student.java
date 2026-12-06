public class Student {
    private int studentID;
    private String name;
    private byte grade;

    public Student(int studentID, String name, byte grade) {
        this.name = name;
        this.studentID = studentID;
        this.grade = grade;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getFullName() {
        return name;
    }

    public void setFullName(String name) {
        this.name = name;
    }

    public byte getGrade() {
        return grade;
    }

    public void setGrade(byte grade) {
        this.grade = grade;
    }

    public void displayInfo() {
        System.out.println("Student ID: " + studentID
        + "\nStudent Name: " + name + "\nStudent grade: " + grade + "\n");
    }

    public void updateGrade(byte grade) {
        this.grade = grade;
    }

    public String hasPassed() {
        if (this.grade >= 50) {
            return "Passed";
        } else {
            return "Failed";
        }
    }

    public char getGradeLetter() {
        if (this.grade > 90 && this.grade <= 100) {
            return 'A';
        } else if (this.grade > 80 && this.grade <= 90) {
            return 'B';
        } else if (this.grade > 70 && this.grade <= 80) {
            return 'C';
        } else if (this.grade > 60 && this.grade <= 70) {
            return 'D';
        } else if (this.grade > 50 && this.grade <= 60) {
            return 'E';
        } else {
            return 'F';
        }
    }
}
