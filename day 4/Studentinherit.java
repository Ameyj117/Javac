class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollnumber;
    String branch;

    Student(String name, int age, int rollnumber, String branch) {
        super(name, age);
        this.rollnumber = rollnumber;
        this.branch = branch;
    }

    void displayStudent() {
        displayPerson();
        System.out.println("Roll Number: " + rollnumber);
        System.out.println("Branch: " + branch);
    }
}

public class Studentinherit {
    public static void main(String[] args) {
        Student s1 = new Student("Amey", 20, 101, "AIML");

        s1.displayStudent();
    }
}