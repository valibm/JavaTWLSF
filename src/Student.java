public class Student {
    private int studentID;
    private String fullName;
    private byte grade;

    public Student(int studentID, String fullName, byte grade) {
        this.fullName = fullName;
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
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public byte getGrade() {
        return grade;
    }

    public void setGrade(byte grade) {
        this.grade = grade;
    }

    public void displayInfo() {
        System.out.println("Student ID: " + studentID
        + "\nStudent Name: " + fullName + "\nStudent grade: " + grade);
    }

    public void updateGrade(byte grade) {
        this.grade = grade;
    }

    public String hasPassed(Student student) {
        if (student.grade >= 50) {
            return "Passed";
        } else {
            return "Failed";
        }
    }
}
