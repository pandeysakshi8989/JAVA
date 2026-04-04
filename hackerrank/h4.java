//Input & Output - Student Information Management System
import java.util.Scanner;

class Student {
    String name;
    int age;
    double cgpa;
    char grade;

    Student(String name, int age, double cgpa, char grade) {
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
        this.grade = grade;
    }

    public void displayDetails() {
        double truncated = ((int)(cgpa * 100)) / 100.0;   // truncate
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.printf("CGPA: %.2f\n", truncated);
        System.out.println("Grade: " + grade);
    }
}

public class  h4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine().trim();
        int age = sc.nextInt();
        double cgpa = sc.nextDouble();
        char grade = sc.next().charAt(0);

        Student s = new Student(name, age, cgpa, grade);
        s.displayDetails();
    }
}
