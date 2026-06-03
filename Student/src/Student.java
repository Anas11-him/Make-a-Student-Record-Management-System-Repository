public class Student {
    int studentId;
    String studentName;
    double cgpa;

    Student(int id, String name, double cgpa) {
        this.studentId = id;
        this.studentName = name;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("Student ID   : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("CGPA         : " + cgpa);
    }

    public static void main(String[] args) {
        Student s = new Student(101, "M.Anas Azeem", 3.75);
        s.display();
    }
}