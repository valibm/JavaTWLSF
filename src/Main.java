public class Main {
    public static void main(String[] args) {
        Student ali = new Student(101, "Ali", (byte) 75);
        Student sara = new Student(102, "Sara", (byte) 45);

        ali.displayInfo();
        sara.displayInfo();

        sara.updateGrade((byte) 65);

        System.out.println("After updating Sara's grade:\nGrade: " + sara.getGrade() + "\n");

        System.out.println("Ali: " + ali.hasPassed());
        System.out.println("Sara: " + sara.hasPassed());
    }
}