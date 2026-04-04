public class In5 {
    
}
interface Serializable {
  	// Marker Interface
}

// Define Person class that implements the marker interface
class Person implements Serializable {
    public Person() {
        System.out.println("Person object created");
    }
}

// Define Animal class does not implement marker interface
class Animal {
    public Animal() {
        System.out.println("Animal object created");
    }
}

public class Geeks
{
    public static void main(String[] args) 
    {
        Person person = new Person();
        Animal animal = new Animal();

        if (person instanceof Serializable)
            System.out.println("Person is serializable");
        else 
            System.out.println("Person is not serializable");
       

        if (animal instanceof Serializable)
            System.out.println("Animal is serializable");
        else
            System.out.println("Animal is not serializable");
    }
}

import java.lang.Cloneable;

// Making class A cloneable using cloneable interface
class A implements Cloneable
{
    int i;
  
    // A class constructor
    public A(int i) {
        this.i = i;
    }

    // Overriding clone() method by simply calling Object class clone() method.
    @Override
    protected Object clone() 
      throws CloneNotSupportedException
    {
        return super.clone();
    }
}

public class Geeks
{
    public static void main(String[] args)
        throws CloneNotSupportedException
    {
        A a = new A(20);

        // cloning 'a' and holding new cloned object reference in b

        // down-casting as clone() return type is Object
        A b = (A)a.clone();

        System.out.println(b.i);
    }
}

import java.io.*;

class A implements Serializable
{
    int i;
    String s;

    // A class constructor
    public A(int i,String s)
    {
        this.i = i;
        this.s = s;
    }
}

public class Geeks
{
    public static void main(String[] args)
      throws IOException, ClassNotFoundException
    {
        A a = new A(20,"GeeksForGeeks");

        // Serializing 'a'
        FileOutputStream fos = new FileOutputStream("xyz.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(a);

        // De-serializing 'a'
        FileInputStream fis = new FileInputStream("xyz.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);
        A b = (A)ois.readObject(); // down-casting object

        System.out.println(b.i+" "+b.s);

        // closing streams
        oos.close();
        ois.close();
    }
}

import java.rmi.Remote;
import java.rmi.RemoteException;

// Remote interface must extend Remote
public interface Hello extends Remote{
    
    String sayHello() throws RemoteException;
}

