
class Student {
    int rollno;
    String name;
    double englishmarks;
    double mathmarks;
    double sciencemarks;

    void DisplayDetails(int rollno, String name, double englishmarks,
                        double mathmarks, double sciencemarks) {
        this.rollno = rollno;
        this.name = name;
        this.englishmarks = englishmarks;
        this.mathmarks = mathmarks;
        this.sciencemarks = sciencemarks;
    }

    double total() {
        return englishmarks + mathmarks + sciencemarks;
    }

    double percentage() {
        return total() / 3;
    }

    void display() {
        System.out.println("Roll No: " + rollno);
        System.out.println("Name: " + name);
        System.out.println("Total: " + total());
        System.out.println("Percentage: " + percentage() + "%");
    }
}

public class Studentdetails {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.DisplayDetails(75, "Amey", 67, 89, 90);
        s1.display();
    }
}
