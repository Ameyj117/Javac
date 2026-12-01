
class Student {

    static String collegeName = "ABC College";
    String studentName;

    Student(String name) {
        studentName = name;
    }

    void display() {
        System.out.println("College Name: " + collegeName);
        System.out.println("Student Name: " + studentName);
        System.out.println();
    }
}

public class CollegeStaticExample {
    public static void main(String[] args) {

        Student s1 = new Student("Amey");
        Student s2 = new Student("Amit");
        Student s3 = new Student("Priya");

        s1.display();
        s2.display();
        s3.display();

        s1.collegeName = "XYZ College";

        System.out.println("After changing college name:\n");

        s1.display();
        s2.display();
        s3.display();
    }
}
