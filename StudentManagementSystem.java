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
    int rollNumber;
    double marks;

    Student(String name, int age, int rollNumber, double marks) {
        super(name, age); 
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    void displayStudent() {
        displayPerson(); 
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }
}

class GraduateStudent extends Student {
    String specialization;

    GraduateStudent(String name, int age, int rollNumber, double marks, String specialization) {
        super(name, age, rollNumber, marks);
        this.specialization = specialization;
    }

    void displayGraduateStudent() {
        displayStudent(); 
        System.out.println("Specialization: " + specialization);
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {

        GraduateStudent[] students = {
            new GraduateStudent("Yash", 22, 101, 88.5, "Computer Science"),
            new GraduateStudent("Amit", 23, 102, 76.0, "Mechanical Engineering"),
            new GraduateStudent("Priya", 21, 103, 91.2, "Information Technology"),
            new GraduateStudent("Sneha", 22, 104, 85.3, "Electronics"),
            new GraduateStudent("Rahul", 24, 105, 79.8, "Civil Engineering")
        };

        System.out.println("---- Graduate Student Details ----\n");

        for (GraduateStudent gs : students) {
            gs.displayGraduateStudent();
            System.out.println();
        }
    }
}
