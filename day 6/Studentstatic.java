class Student {
    static String institute = "The tech forge academy";
     int rollno;
    Student(int rollno) {
        this.rollno = rollno;
    }
    static void showInstitute() {
        System.out.println(institute);
    }
}

public class Studentstatic {
    public static void main(String[] args) {
Student.showInstitute();
Student a = new Student(1);
Student b = new Student(2);
a.rollno = 30;
a.institute = "My academy";
System.out.println("Roll number of student a: " + a.rollno);
System.out.println("Roll number of student b: " + b.rollno);
System.out.println(a.institute);
System.out.println(b.institute);
    }
}