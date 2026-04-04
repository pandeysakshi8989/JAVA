import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student {
    public Student() {}

    // creating object of class Test 
}

class Geeks implements Cloneable {
    String name = "GeeksForGeeks";

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

class Student2 implements Serializable {
    private String name;
    public Student2(String name) { this.name = name; }
    public String toString() { return "Student: " + name; }
}

public class Objects {
    public static void main(String[] args) {
        try {
            Class<?> c = Class.forName("Student");
            Student s = (Student) c.getDeclaredConstructor().newInstance();
            System.out.println(s);
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            Geeks g1 = new Geeks();
            Geeks g2 = (Geeks) g1.clone();
            System.out.println(g2.name);
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream("student.ser"))) {
            out.writeObject(new Student2("Alice"));
        } catch (IOException e) { e.printStackTrace(); }

        try (ObjectInputStream in =
                new ObjectInputStream(new FileInputStream("student.ser"))) {
            Student2 s = (Student2) in.readObject();
            System.out.println(s);
        } catch (Exception e) { e.printStackTrace(); }


        //Test t = new Test();

        // Test test = new Test();
        // test = new Test();

        // Animal obj = new Dog();
        // obj = new Cat();
        //Anonymous objects
        // new Dog("Max", "Labrador", 3, "Black").getName();

    }
}

